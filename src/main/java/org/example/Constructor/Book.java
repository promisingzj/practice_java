package org.example.Constructor;

public class Book {
    private String title;
    private double price;

    // 带参数的构造函数
    public Book(String title, double price) {
        this.title = title;
        this.price = price;
    }

    public void showDetails() {
        System.out.println("书名：" + title + "，价格：" + price + "元");
    }

    public static void main(String[] args) {
        Book b1 = new Book("Java编程思想", 99.0);
        b1.showDetails(); // 输出：书名：Java编程思想，价格：99.0元
    }
}