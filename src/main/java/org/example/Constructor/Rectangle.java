package org.example.Constructor;

public class Rectangle {
    private double length;
    private double width;

    // 无参构造函数
    public Rectangle() {
        length = 1.0;
        width = 1.0;
    }

    // 带一个参数的构造函数（正方形）
    public Rectangle(double side) {
        length = side;
        width = side;
    }

    // 带两个参数的构造函数
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double getArea() {
        return length * width;
    }

    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(5.0);
        Rectangle r3 = new Rectangle(4.0, 6.0);

        System.out.println("矩形1面积：" + r1.getArea()); // 输出：1.0
        System.out.println("矩形2面积：" + r2.getArea()); // 输出：25.0
        System.out.println("矩形3面积：" + r3.getArea()); // 输出：24.0
    }
}