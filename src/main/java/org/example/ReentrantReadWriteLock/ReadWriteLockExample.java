package org.example.ReentrantReadWriteLock;

public class ReadWriteLockExample {
    private static final int READER_THREADS = 5;
    private static final int WRITER_THREADS = 2;
    private static final int OPERATIONS_PER_THREAD = 1000;

    /**
     * 1. 数据竞争问题
     * 当多个线程同时执行value++时：
     * 线程A和线程B可能同时读取到相同的 value值（例如都读到500）
     * 两个线程各自加1（都得到501）
     * 两个线程都写入501
     * 结果：两次递增操作只生效了一次
     * 2. 最终值小于预期
     * 在 ReadWriteLockExample中，有2个写线程，每个执行1000次递增，理论上最终值应该是2000。但由于没有锁保护，许多递增操作会"丢失"，导致最终值远小于2000。
     * @param args
     * @throws InterruptedException
     */
    public static void main(String[] args) throws InterruptedException {
        SharedData data = new SharedData();
        Thread[] threads = new Thread[READER_THREADS + WRITER_THREADS];

        // 创建读线程
        for (int i = 0; i < READER_THREADS; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < OPERATIONS_PER_THREAD; j++) {
                    int value = data.read();
                    // 模拟读取后的处理
//                    if (value % 100 == 0) {
//                        System.out.println(Thread.currentThread().getName() + " read: " + value);
//                    }
                }
            }, "Reader-" + i);
        }

        // 创建写线程
        for (int i = 0; i < WRITER_THREADS; i++) {
            threads[READER_THREADS + i] = new Thread(() -> {
                for (int j = 0; j < OPERATIONS_PER_THREAD; j++) {
                    data.write();
                    // 模拟写入后的处理
//                    if (j % 100 == 0) {
//                        System.out.println(Thread.currentThread().getName() + " wrote: " + j);
//                    }
                }
            }, "Writer-" + i);
        }

        // 启动所有线程
        for (Thread thread : threads) {
            thread.start();
        }

        // 等待所有线程完成
        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println("Final value: " + data.read());
    }
}