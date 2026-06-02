package org.example.RedissonTest;

import org.redisson.Redisson;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;

import java.util.concurrent.TimeUnit;

public class RedissonLockExample {

    public static void main(String[] args) {
        // 创建配置，连接到Redis服务器
        Config config = new Config();
        config.useSingleServer().setAddress("redis://localhost:6379");

        // 创建Redisson客户端
        RedissonClient redisson = Redisson.create(config);

        // 获取锁对象
        RLock lock = redisson.getLock("myLock");

        try {
            // 尝试获取锁，等待100秒，自动释放时间30秒
            boolean isLocked = lock.tryLock(100, TimeUnit.SECONDS);
            if (isLocked) {
                try {
                    // 获得锁后执行的业务逻辑
                    System.out.println("获取到锁，执行关键业务逻辑");
                    Thread.sleep(100000); // 模拟业务处理时间
                } finally {
                    // 释放锁
                    lock.unlock();
                    System.out.println("释放锁");
                }
            } else {
                System.out.println("未能获取到锁");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            // 关闭Redisson客户端
            redisson.shutdown();
        }
    }
}    