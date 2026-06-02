package org.example.Constructor;

public class Student {
    private String name;
    private int age;

    // 无参构造函数
    public Student() {
        name = "未知";
        age = 0;
    }

    public void displayInfo() {
        System.out.println("姓名：" + name + "，年龄：" + age);
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.displayInfo(); // 输出：姓名：未知，年龄：0
    }
}