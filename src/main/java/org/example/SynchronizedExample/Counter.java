package org.example.SynchronizedExample;

class Counter {
    private int value = 0;
    private final Object printLock = new Object(); // 用于同步块的锁对象

    // 同步方法：锁住当前实例（this）
    public synchronized void increment() {
        value++;
    }

    // 普通方法，但内部使用同步块
    public void safePrint() {
        synchronized (printLock) { // 锁住指定对象
//            // 临界区代码
//            System.out.println("Value: " + value);
            value++;
        }
    }

    // 获取值的同步方法
    public synchronized int getValue() {
        return value;
    }
}    