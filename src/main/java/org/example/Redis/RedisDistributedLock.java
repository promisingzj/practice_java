package org.example.Redis;

import redis.clients.jedis.Jedis;
import redis.clients.jedis.params.SetParams;

import java.util.Collections;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
//使用原生的redis中的setnx实现分布式锁无法实现锁的可重入问题
public class RedisDistributedLock {
    private static final String LOCK_KEY = "distributed_lock";
    private static final String UNLOCK_SCRIPT =
            "if redis.call('get', KEYS[1]) == ARGV[1] then " +
                    "    return redis.call('del', KEYS[1]) " +
                    "else " +
                    "    return 0 " +
                    "end";

    private final Jedis jedis;
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

    public RedisDistributedLock(String host, int port) {
        this.jedis = new Jedis(host, port);
    }

    /**
     * 获取分布式锁
     *
     * @param lockTimeout    锁的超时时间（毫秒）
     * @param acquireTimeout 获取锁的超时时间（毫秒）
     * @return 锁的唯一标识，获取失败返回null
     */
    public String acquireLock(long lockTimeout, long acquireTimeout) {
        String lockValue = UUID.randomUUID().toString();
        long endTime = System.currentTimeMillis() + acquireTimeout;

        SetParams params = new SetParams();
        params.nx(); // 仅当键不存在时设置
        params.px(lockTimeout); // 设置过期时间（毫秒）

        while (System.currentTimeMillis() < endTime) {
            // 使用SETNX+EXPIRE原子操作获取锁
            String result = jedis.set(LOCK_KEY, lockValue, params);
            if ("OK".equals(result)) {
                // 锁获取成功，启动看门狗自动续期
                scheduleRenewal(lockValue, lockTimeout);
                return lockValue;
            }

            // 短暂休眠避免CPU竞争
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return null;
            }
        }

        return null; // 获取锁超时
    }

    /**
     * 释放分布式锁
     *
     * @param lockValue 锁的唯一标识
     * @return 是否成功释放锁
     */
    public boolean releaseLock(String lockValue) {
        // 使用Lua脚本确保原子性：先验证锁持有者，再释放锁
        Object result = jedis.eval(UNLOCK_SCRIPT, Collections.singletonList(LOCK_KEY),
                Collections.singletonList(lockValue));
        return Long.valueOf(1).equals(result);
    }

    /**
     * 看门狗机制：自动续期锁
     */
    private void scheduleRenewal(String lockValue, long lockTimeout) {
        // 设置续期任务，在锁过期时间的1/3时执行
        long renewalTime = lockTimeout / 3;

        scheduler.schedule(() -> {
            if (isLockHeld(lockValue)) {
                // 延长锁的过期时间
                jedis.pexpire(LOCK_KEY, lockTimeout);
                // 递归调用，继续续期
                scheduleRenewal(lockValue, lockTimeout);
            }
        }, renewalTime, TimeUnit.MILLISECONDS);
    }

    /**
     * 检查当前线程是否持有锁
     */
    private boolean isLockHeld(String lockValue) {
        String currentValue = jedis.get(LOCK_KEY);
        return lockValue.equals(currentValue);
    }

    /**
     * 关闭资源
     */
    public void close() {
        scheduler.shutdownNow();
        jedis.close();
    }
    // 使用示例
    public static void main(String[] args) throws InterruptedException {
        RedisDistributedLock lock = new RedisDistributedLock("localhost", 6379);

        // 尝试获取锁，超时时间10秒，锁持有时间30秒
        String lockValue = lock.acquireLock(30_000, 10_000);

        if (lockValue != null) {
            try {
                System.out.println("获取锁成功，执行业务逻辑...");
                Thread.sleep(5000); // 模拟业务执行
            } finally {
                // 释放锁
                boolean released = lock.releaseLock(lockValue);
                System.out.println("释放锁结果: " + released);
            }
        } else {
            System.out.println("获取锁失败");
        }

        lock.close();
    }
}

