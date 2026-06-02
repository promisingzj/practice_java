package org.example.ReentrantReadWriteLock;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

class SharedData {
    private int value = 0;
    //读写锁允许多个线程同时进行读操作，但写操作时会独占锁
    private final ReadWriteLock rwLock = new ReentrantReadWriteLock();

    // 读操作：允许多个线程同时读取
    public int read() { 
        rwLock.readLock().lock();
        try {
            return value;
        } finally {
            rwLock.readLock().unlock();
        }
    }

    // 写操作：同一时间只允许一个线程写入
    public void write() {
        rwLock.writeLock().lock();
        try {
//            value = newValue;
            value++;
        } finally {
            rwLock.writeLock().unlock();
        }
    }
}    