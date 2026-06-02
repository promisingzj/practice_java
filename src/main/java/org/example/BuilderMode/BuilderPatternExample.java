package org.example.BuilderMode;

// 主类演示
public class BuilderPatternExample {
    public static void main(String[] args) {
        // 使用建造者模式创建电脑对象
        Computer gamingPc = new Computer.Builder("Intel i9", "32GB", "1TB SSD")
                .setGraphicsCard("NVIDIA RTX 4090")
                .setHasKeyboard(true)
                .setHasMouse(true)
                .build();

        Computer basicPc = new Computer.Builder("AMD Ryzen 5", "16GB", "512GB SSD")
                .build();

        System.out.println("游戏电脑配置: " + gamingPc);
        System.out.println("基础电脑配置: " + basicPc);
    }
}