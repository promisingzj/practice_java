package org.example.FactoryMode;

// 具体产品类：三角形
class Triangle implements Shape {
    @Override
    public void draw() {
        System.out.println("绘制三角形");
    }
}
