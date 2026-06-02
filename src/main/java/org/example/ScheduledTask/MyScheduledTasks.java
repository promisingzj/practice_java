package org.example.ScheduledTask;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class MyScheduledTasks {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // 固定速率执行：每隔5秒执行一次（以上一次任务开始时间计算）
//    @Scheduled(fixedRate = 5000)
    public void fixedRateTask() {
        String time = LocalDateTime.now().format(formatter);
        System.out.println("【固定速率任务】执行时间：" + time);
    }
//
//    // 固定延迟执行：上一次任务结束后，延迟3秒再执行
//    @Scheduled(fixedDelay = 3000)
//    public void fixedDelayTask() {
//        String time = LocalDateTime.now().format(formatter);
//        System.out.println("【固定延迟任务】执行时间：" + time);
//        try {
//            // 模拟任务执行耗时1秒
//            Thread.sleep(1000);
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//        }
//    }
//
//    // 初始延迟：启动后延迟2秒再执行第一次任务，之后每隔4秒执行一次
//    @Scheduled(initialDelay = 2000, fixedRate = 4000)
//    public void initialDelayTask() {
//        String time = LocalDateTime.now().format(formatter);
//        System.out.println("【初始延迟任务】执行时间：" + time);
//    }
//
//    // Cron表达式：每天的10:15:00执行（支持复杂的时间配置）
//    @Scheduled(cron = "0 15 10 * * ?")
//    public void cronTask() {
//        String time = LocalDateTime.now().format(formatter);
//        System.out.println("【Cron任务】执行时间：" + time);
//    }
}
