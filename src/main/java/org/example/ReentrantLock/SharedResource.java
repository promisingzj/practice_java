package org.example.ReentrantLock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class SharedResource {
    private int value = 0;
    //显示锁
    private final Lock lock = new ReentrantLock();

    public void safeIncrement() {
        lock.lock(); // 获取锁
        try {
            // 临界区代码
            value++;
        } finally {
            lock.unlock(); // 释放锁
        }
    }

    public int getValue() {
        lock.lock();
        try {
            return value;
        } finally {
            lock.unlock();
        }
    }
}    