package org.example.ReentrantLock;

public class LockExample {
    private static final int THREAD_COUNT = 3;
    private static final int INCREMENTS_PER_THREAD = 10000;

    public static void main(String[] args) throws InterruptedException {
        SharedResource resource = new SharedResource();
        Thread[] threads = new Thread[THREAD_COUNT];

        // 创建并启动多个线程
        for (int i = 0; i < THREAD_COUNT; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < INCREMENTS_PER_THREAD; j++) {
                    resource.safeIncrement();
                }
            });
            threads[i].start();
        }

        // 等待所有线程完成thread.join()会阻塞当前线程（这里是主线程），直到被调用的线程（thread）执行完毕。通过循环调用每个子线程的join()方法，主线程会依次等待所有子线程完成。
        for (Thread thread : threads) {
            thread.join();
        }
        // 输出最终结果
        System.out.println("Expected result: " + (THREAD_COUNT * INCREMENTS_PER_THREAD));
        System.out.println("Actual result: " + resource.getValue());
    }
    
}
