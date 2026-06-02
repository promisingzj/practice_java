package org.example.FairVsNonfairLock;


public class FairVsNonfairLockExample {
    private static final int THREAD_COUNT = 5;
    private static final int OPERATIONS_PER_THREAD = 3;

    public static void main(String[] args) throws InterruptedException {
        System.out.println("===== 非公平锁演示 =====");
        testLock(false); // 非公平锁
        Thread.sleep(1000); // 确保前一个测试完全结束
        System.out.println("\n===== 公平锁演示 =====");
        testLock(true);  // 公平锁
    }

    private static void testLock(boolean isFair) throws InterruptedException {
        SharedResource resource = new SharedResource(isFair);
        Thread[] threads = new Thread[THREAD_COUNT];

        // 创建并命名线程（便于观察执行顺序）
        for (int i = 0; i < THREAD_COUNT; i++) {
            final int threadId = i;
            threads[i] = new Thread(() -> {
                for (int j = 0; j < OPERATIONS_PER_THREAD; j++) {
                    resource.accessResource(threadId);
                    // 短暂休眠，模拟操作耗时
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }, "Thread-" + i);
        }

        // 启动所有线程
        for (Thread thread : threads) {
            thread.start();
        }

        // 等待所有线程完成
        for (Thread thread : threads) {
            thread.join();
        }
    }
}
