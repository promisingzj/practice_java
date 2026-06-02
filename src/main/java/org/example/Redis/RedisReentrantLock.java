package org.example.Redis;

import redis.clients.jedis.Jedis;
import redis.clients.jedis.params.SetParams;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

public class RedisReentrantLock {
    private final Jedis jedis;
    private final String lockKey;
    private final ThreadLocal<LockData> threadLocal = new ThreadLocal<>();
    private static final String LUA_RELEASE_SCRIPT = 
        "if redis.call('get', KEYS[1]) == ARGV[1] then " +
        "    local count = tonumber(redis.call('hget', KEYS[1], 'count')); " +
        "    if count > 1 then " +
        "        redis.call('hincrby', KEYS[1], 'count', -1); " +
        "        return 0; " +
        "    else " +
        "        redis.call('del', KEYS[1]); " +
        "        return 1; " +
        "    end; " +
        "else " +
        "    return -1; " +
        "end";

    public RedisReentrantLock(Jedis jedis, String lockKey) {
        this.jedis = jedis;
        this.lockKey = lockKey;
    }

    public boolean tryLock(long timeoutMillis) {
        String threadId = UUID.randomUUID().toString();
        long startTime = System.currentTimeMillis();
        LockData lockData = threadLocal.get();

        // 检查是否已持有锁（可重入）
        if (lockData != null) {
            lockData.count.incrementAndGet();
            return true;
        }

        // 尝试获取新锁
        while (System.currentTimeMillis() - startTime < timeoutMillis) {
            // 使用Hash结构存储锁信息：持有者和重入次数
            Map<String, String> lockInfo = new HashMap<>();
            lockInfo.put("owner", threadId);
            lockInfo.put("count", "1");

            // 使用SETNX保证原子性
            // 错误的用法 这个错误是因为Jedis的set方法参数使用不正确。在较新版本的Jedis中，需要使用SetParams对象来设置参数。
//            String result = jedis.set(lockKey, "locked", "NX", "PX", timeoutMillis);
            SetParams params = new SetParams();
            params.nx(); // 仅当键不存在时设置
            params.px(timeoutMillis); // 设置过期时间（毫秒）

            String result = jedis.set(lockKey, threadId, params);
            if ("OK".equals(result)) {
                // 成功获取锁，设置详细信息
                jedis.hmset(lockKey + ":data", lockInfo);
                threadLocal.set(new LockData(threadId, new AtomicInteger(1)));
                return true;
            }

            // 短暂休眠避免CPU竞争
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
        }

        return false;
    }

    public boolean unlock() {
        LockData lockData = threadLocal.get();
        if (lockData == null) {
            return false; // 未持有锁
        }

        // 减少重入次数
        int currentCount = lockData.count.decrementAndGet();
        if (currentCount > 0) {
            // 更新Redis中的计数
            jedis.hincrBy(lockKey + ":data", "count", -1);
            return true;
        }

        // 最后一次释放，执行Lua脚本删除锁
        Object result = jedis.eval(LUA_RELEASE_SCRIPT, 1, lockKey, lockData.threadId);
        threadLocal.remove();
        return Long.valueOf(1).equals(result);
    }

    private static class LockData {
        final String threadId;
        final AtomicInteger count;

        public LockData(String threadId, AtomicInteger count) {
            this.threadId = threadId;
            this.count = count;
        }
    }
}