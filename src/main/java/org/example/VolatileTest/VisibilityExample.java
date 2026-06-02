package org.example.VolatileTest;

public class VisibilityExample {
    private static  boolean flag = false;

    public static void main(String[] args) {
        // 线程A
        new Thread(() -> {
            while (!flag) {
                // 循环等待
            }
            System.out.println("线程A：检测到flag被修改为true");
        }).start();

        // 线程B
        new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            flag = true;
            System.out.println("线程B：已将flag修改为true");
        }).start();
    }
}