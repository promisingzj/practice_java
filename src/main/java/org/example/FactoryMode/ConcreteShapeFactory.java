//package org.example.FactoryMode;
//
//// 具体工厂类
//class ConcreteShapeFactory implements ShapeFactory {
//    @Override
//    public Shape createShape(String shapeType) {
//        return switch (shapeType.toLowerCase()) {
//            case "circle" -> new Circle();
//            case "rectangle" -> new Rectangle();
//            case "triangle" -> new Triangle();
//            default -> throw new IllegalArgumentException("未知的图形类型: " + shapeType);
//        };
//    }
//}