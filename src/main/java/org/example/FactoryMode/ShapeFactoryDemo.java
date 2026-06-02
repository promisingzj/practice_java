//package org.example.FactoryMode;
//
//// 使用示例
//public class ShapeFactoryDemo {
//    public static void main(String[] args) {
//        ShapeFactory factory = new ConcreteShapeFactory();
//
//        // 创建圆形
//        Shape circle = factory.createShape("circle");
//        circle.draw();
//
//        // 创建矩形
//        Shape rectangle = factory.createShape("rectangle");
//        rectangle.draw();
//
//        // 创建三角形
//        Shape triangle = factory.createShape("triangle");
//        triangle.draw();
//
//        // 尝试创建未知类型（会抛出异常）
//        try {
//            factory.createShape("square");
//        } catch (IllegalArgumentException e) {
//            System.out.println(e.getMessage());
//        }
//    }
//}