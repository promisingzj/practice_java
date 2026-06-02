package org.example;

import org.example.Redis.RedisReentrantLock;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import redis.clients.jedis.Jedis;

import static org.junit.Assert.*;

public class RedisReentrantLockTest {
    private Jedis jedis;
    private static final String LOCK_KEY = "test_reentrant_lock";

    @Before
    public void setUp() {
        jedis = new Jedis("localhost", 6379);
        // 清除可能残留的锁
        jedis.del(LOCK_KEY);
        jedis.del(LOCK_KEY + ":data");
    }

    @After
    public void tearDown() {
        if (jedis != null) {
            jedis.close();
        }
    }

    // 测试同一线程可重入获取锁
    @Test
    public void testReentrantLocking() {
        RedisReentrantLock lock = new RedisReentrantLock(jedis, LOCK_KEY);

        
        // 第一次获取锁
        assertTrue(lock.tryLock(100000));
//        String s = jedis.get(LOCK_KEY);
        assertNotNull(jedis.get(LOCK_KEY)); // 锁存在即可

        // 检查Redis中的锁状态
//        assertEquals("locked", jedis.get(LOCK_KEY));
        assertEquals("1", jedis.hget(LOCK_KEY + ":data", "count"));
        
        // 同一线程再次获取锁（重入）
        assertTrue(lock.tryLock(1000));
        // 检查计数增加
        assertEquals("2", jedis.hget(LOCK_KEY + ":data", "count"));
        
        // 释放一次锁
        assertTrue(lock.unlock());
        assertEquals("1", jedis.hget(LOCK_KEY + ":data", "count"));
        
        // 再次释放锁
        assertTrue(lock.unlock());
        // 检查锁已完全释放
        assertNull(jedis.get(LOCK_KEY));
        assertNull(jedis.hget(LOCK_KEY + ":data", "count"));
    }

    // 测试不同线程间不可重入
    @Test
    public void testNonReentrantAcrossThreads() throws InterruptedException {
        RedisReentrantLock lock = new RedisReentrantLock(jedis, LOCK_KEY);
        
        // 主线程获取锁
        assertTrue(lock.tryLock(1000));
        
        // 创建另一个线程尝试获取同一个锁
        Thread otherThread = new Thread(() -> {
            assertFalse(lock.tryLock(500)); // 应该无法获取锁
        });
        otherThread.start();
        otherThread.join();
        
        // 释放主线程的锁
        assertTrue(lock.unlock());
    }

    // 测试锁的释放必须与获取顺序匹配
    @Test
    public void testUnlockOrder() {
        RedisReentrantLock lock = new RedisReentrantLock(jedis, LOCK_KEY);
        
        // 三次重入获取锁
        assertTrue(lock.tryLock(1000));
        assertTrue(lock.tryLock(1000));
        assertTrue(lock.tryLock(1000));
        
        // 必须按相反顺序释放
        assertTrue(lock.unlock());
        assertTrue(lock.unlock());
        assertTrue(lock.unlock());
        
        // 锁已完全释放，再次释放应失败
        assertFalse(lock.unlock());
    }
}