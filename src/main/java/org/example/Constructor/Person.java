package org.example.Constructor;

public class Person {
    private String name;
    private int age;
    private String address;

    // 最基本的构造函数
    public Person(String name) {
        this.name = name;
        this.age = 0;
        this.address = "未填写";
    }

    // 调用上面的构造函数
    public Person(String name, int age) {
        this(name);
        this.age = age;
    }

    // 调用上面的构造函数
    public Person(String name, int age, String address) {
        this(name, age);
        this.address = address;
    }

    public void printInfo() {
        System.out.println("姓名：" + name + "，年龄：" + age + "，地址：" + address);
    }

    public static void main(String[] args) {
        Person p1 = new Person("张三");
        Person p2 = new Person("李四", 25);
        Person p3 = new Person("王五", 30, "北京市");

        p1.printInfo(); // 输出：姓名：张三，年龄：0，地址：未填写
        p2.printInfo(); // 输出：姓名：李四，年龄：25，地址：未填写
        p3.printInfo(); // 输出：姓名：王五，年龄：30，地址：北京市
    }
}