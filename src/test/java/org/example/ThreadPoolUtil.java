package org.example;

import java.util.concurrent.*;

import java.util.concurrent.atomic.AtomicBoolean;

/**

- 线程池工具类：基于ThreadPoolExecutor手动配置，避免OOM风险，支持自定义参数
  */
  public class ThreadPoolUtil {
  // 线程池实例（单例模式，确保全局唯一）
  private static volatile ThreadPoolExecutor executor;
  // 线程池是否已关闭的标记
  private static final AtomicBoolean isShutdown = new AtomicBoolean(false);
  // 私有构造方法：禁止外部实例化
  private ThreadPoolUtil() {}
  /**
  - 获取线程池实例（懒加载，第一次使用时初始化）
  - @return 配置好的ThreadPoolExecutor
    */
    public static ThreadPoolExecutor getExecutor() {
    if (executor == null) {
        synchronized (ThreadPoolUtil.class) {
            if (executor == null) {
                // 1. 获取CPU核心数（作为线程数基准）
                int cpuCore = Runtime.getRuntime().availableProcessors();
                System.out.println("当前CPU核心数：" + cpuCore);
                // 2. 配置核心参数（可根据业务场景调整）
                int corePoolSize = cpuCore; // 核心线程数：默认=CPU核心数（适合CPU密集型）
                int maxPoolSize = cpuCore * 2; // 最大线程数：默认=CPU核心数×2（应对突发任务）
                long keepAliveTime = 0L; // 空闲线程存活时间：核心线程不回收（固定线程池特性）
                TimeUnit unit = TimeUnit.MILLISECONDS; // 时间单位：毫秒
                // 有界队列：限制任务堆积数量（防止OOM，大小根据业务评估）
                BlockingQueue<Runnable> workQueue = new ArrayBlockingQueue<>(1000);
                // 线程工厂：默认工厂（可自定义线程名称、优先级等）
                ThreadFactory threadFactory = new ThreadFactory() {
                    private int count = 1; // 线程计数器
                    @Override
                    public Thread newThread(Runnable r) {
                        Thread thread = new Thread(r);
                        thread.setName("custom-pool-thread-" + count++); // 自定义线程名称（便于日志排查）
                        thread.setDaemon(false); // 非守护线程（避免主线程退出后强制中断任务）
                        return thread;
                    }
                };
                // 拒绝策略：队列满时的处理方式（根据业务选择）
                // CallerRunsPolicy：让提交任务的线程自己执行（放缓提交速度，适合非核心任务）
                RejectedExecutionHandler handler = new ThreadPoolExecutor.CallerRunsPolicy();
                // 3. 初始化线程池
                executor = new ThreadPoolExecutor(
                        corePoolSize,
                        maxPoolSize,
                        keepAliveTime,
                        unit,
                        workQueue,
                        threadFactory,
                        handler
                );
                // 可选：允许核心线程超时回收（默认false，固定线程池建议保持默认）
                // executor.allowCoreThreadTimeOut(false);
            }
        }
    }
    return executor;
    }
  /**
  - 提交 Runnable 任务（无返回值）
  - @param task 待执行的任务
    */
    public static void submit(Runnable task) {
    checkShutdown();
    getExecutor().submit(task);
    }
  /**
  - 提交 Callable 任务（有返回值）
  - @param task 待执行的任务
  - @param <T> 返回值类型
  - @return Future对象，用于获取结果
    */
    public static <T> Future<T> submit(Callable<T> task) {
    checkShutdown();
    return getExecutor().submit(task);
    }
  /**
  - 安全关闭线程池
  - 步骤：1. 停止接收新任务 2. 等待已提交任务完成 3. 强制终止超时任务
  - @param timeout 等待超时时间（毫秒）
    */
    public static void shutdown(int timeout) {
    if (isShutdown.compareAndSet(false, true) && executor != null) {
        executor.shutdown(); // 停止接收新任务，等待已提交任务执行完毕
        try {
            // 等待指定时间让任务完成，超时则强制终止
            if (!executor.awaitTermination(timeout, TimeUnit.MILLISECONDS)) {
                executor.shutdownNow(); // 强制终止所有正在执行的任务
                System.out.println("线程池已强制关闭未完成的任务");
            } else {
                System.out.println("线程池已安全关闭");
            }
        } catch (InterruptedException e) {
            executor.shutdownNow(); // 等待被中断时，强制关闭
            Thread.currentThread().interrupt(); // 保留中断标记
        }
        executor = null; // 释放引用
    }
    }
  /**
  - 检查线程池是否已关闭（防止向已关闭的线程池提交任务）
    */
    private static void checkShutdown() {
    if (isShutdown.get()) {
        throw new IllegalStateException("线程池已关闭，无法提交新任务");
    }
    }
  /**
  - 获取线程池当前状态信息（用于监控）
  - @return 状态描述
    */
    public static String getStatus() {
    if (executor == null) {
        return "线程池未初始化";
    }
    return String.format(
            "线程池状态：核心线程数=%d，活跃线程数=%d，最大线程数=%d，" +
                    "任务队列大小=%d，已完成任务数=%d，总任务数=%d",
            executor.getCorePoolSize(),
            executor.getActiveCount(),
            executor.getMaximumPoolSize(),
            executor.getQueue().size(),
            executor.getCompletedTaskCount(),
            executor.getTaskCount()
    );
    }
    }
