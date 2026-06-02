package org.example.VolatileTest;

/**
 * 在这个例子中，instance = new Singleton()这行代码可能会被重排序，
 * 变成先分配内存空间，然后直接返回引用，最后再进行对象的初始化。
 * 如果另一个线程在对象还未完成初始化时就使用了这个引用，就会出现问题。
 * 而使用volatile关键字可以禁止这种重排序
 * 双重检查锁定单例模式是一种非常高效且线程安全的单例实现方式
 * 这种模式在需要延迟初始化的场景中尤为适用
 */
public class Singleton {
    private static volatile Singleton instance;

    private Singleton() {}

    public static Singleton getInstance() {
        if (instance == null) {
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton(); // 可能会出现指令重排序
                }
            }
        }
        return instance;
    }
}