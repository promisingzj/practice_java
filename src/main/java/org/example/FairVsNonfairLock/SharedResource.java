package org.example.FairVsNonfairLock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class SharedResource {
    private final Lock lock;

    public SharedResource(boolean isFair) {
        this.lock = new ReentrantLock(isFair); // 指定是否为公平锁
    }

    public void accessResource(int threadId) {
        lock.lock();
        try {
            // 打印获取锁的线程ID和等待队列长度
            System.out.printf("%s 获取锁（公平性: %b），等待队列长度: %d%n",
                    Thread.currentThread().getName(),
                    ((ReentrantLock) lock).isFair(),
                    ((ReentrantLock) lock).getQueueLength());
        } finally {
            lock.unlock();
        }
    }
}    