package org.example.BuilderMode;

// 产品类：电脑
class Computer {
    private String cpu;
    private String ram;
    private String storage;
    private String graphicsCard;
    private boolean hasKeyboard;
    private boolean hasMouse;

    // 私有构造函数，只能通过Builder创建
    private Computer(Builder builder) {
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.graphicsCard = builder.graphicsCard;
        this.hasKeyboard = builder.hasKeyboard;
        this.hasMouse = builder.hasMouse;
    }

    // Getter方法
    public String getCpu() { return cpu; }
    public String getRam() { return ram; }
    public String getStorage() { return storage; }
    public String getGraphicsCard() { return graphicsCard; }
    public boolean hasKeyboard() { return hasKeyboard; }
    public boolean hasMouse() { return hasMouse; }

    @Override
    public String toString() {
        return "Computer{" +
                "cpu='" + cpu + '\'' +
                ", ram='" + ram + '\'' +
                ", storage='" + storage + '\'' +
                ", graphicsCard='" + graphicsCard + '\'' +
                ", hasKeyboard=" + hasKeyboard +
                ", hasMouse=" + hasMouse +
                '}';
    }

    // 静态内部Builder类
    public static class Builder {
        private String cpu;
        private String ram;
        private String storage;
        private String graphicsCard;
        private boolean hasKeyboard;
        private boolean hasMouse;

        // 必选参数通过构造函数传入
        public Builder(String cpu, String ram, String storage) {
            this.cpu = cpu;
            this.ram = ram;
            this.storage = storage;
        }

        // 可选参数通过方法链设置
        public Builder setGraphicsCard(String graphicsCard) {
            this.graphicsCard = graphicsCard;
            return this;
        }

        public Builder setHasKeyboard(boolean hasKeyboard) {
            this.hasKeyboard = hasKeyboard;
            return this;
        }

        public Builder setHasMouse(boolean hasMouse) {
            this.hasMouse = hasMouse;
            return this;
        }

        // 构建方法
        public Computer build() {
            // 可以添加参数验证逻辑
            if (ram == null || ram.isEmpty()) {
                throw new IllegalArgumentException("RAM不能为空");
            }
            return new Computer(this);
        }
    }
}
