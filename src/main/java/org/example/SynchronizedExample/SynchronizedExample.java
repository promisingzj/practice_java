package org.example.SynchronizedExample;

public class SynchronizedExample {
    private static final int THREAD_COUNT = 3;
    private static final int INCREMENTS_PER_THREAD = 10000;

    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();
        Thread[] threads = new Thread[THREAD_COUNT];

        // 创建并启动多个线程
        for (int i = 0; i < THREAD_COUNT; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < INCREMENTS_PER_THREAD; j++) {
//                    counter.increment(); // 同步方法
                    counter.safePrint(); // 同步块
                }
            });
            threads[i].start();
        }

        // 等待所有线程完成
        for (Thread thread : threads) {
            thread.join();
        }

        // 输出最终结果
        System.out.println("Expected result: " + (THREAD_COUNT * INCREMENTS_PER_THREAD));
        System.out.println("Actual result: " + counter.getValue());
    }
}