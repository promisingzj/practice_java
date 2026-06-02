package org.example.Eum;

import java.util.Arrays;

// 定义表示月份的枚举类
enum Month {
    JANUARY(1, "一月", 31),
    FEBRUARY(2, "二月", 28),
    MARCH(3, "三月", 31),
    APRIL(4, "四月", 30),
    MAY(5, "五月", 31),
    JUNE(6, "六月", 30),
    JULY(7, "七月", 31),
    AUGUST(8, "八月", 31),
    SEPTEMBER(9, "九月", 30),
    OCTOBER(10, "十月", 31),
    NOVEMBER(11, "十一月", 30),
    DECEMBER(12, "十二月", 31);

    // 枚举成员变量
    private final int number;
    private final String chineseName;
    private final int days;

    // 枚举构造方法（必须为private）
    Month(int number, String chineseName, int days) {
        this.number = number;
        this.chineseName = chineseName;
        this.days = days;
    }

    // 成员方法
    public int getNumber() {
        return number;
    }

    public String getChineseName() {
        return chineseName;
    }

    public int getDays() {
        // 二月特殊处理（简化版，未考虑闰年）
        return this == FEBRUARY ? days + 1 : days;
    }

    // 静态方法：通过数字获取月份
    public static Month getByNumber(int number) {
        for (Month month : values()) {
            if (month.number == number) {
                return month;
            }
        }
        throw new IllegalArgumentException("无效的月份数字: " + number);
    }
}

// 定义表示颜色的枚举类
enum Color {
    RED("#FF0000", "红色"),
    GREEN("#00FF00", "绿色"),
    BLUE("#0000FF", "蓝色"),
    YELLOW("#FFFF00", "黄色");

    private final String code;
    private final String name;

    Color(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name + "(" + code + ")";
    }
}

public class EnumDemo {
    public static void main(String[] args) {

        //使用枚举的values
        // 使用values()方法获取所有枚举值
        System.out.println("=== 所有月份 ===");
        Month[] months = Month.values();
        for (Month month : months) {
            System.out.println(month);
        }
        // 使用Month枚举
        System.out.println("=== 月份枚举示例 ===");
        Month currentMonth = Month.OCTOBER;
        System.out.println("当前月份: " + currentMonth);
        System.out.println("月份数字: " + currentMonth.getNumber());
        System.out.println("中文名称: " + currentMonth.getChineseName());
        System.out.println("天数: " + currentMonth.getDays());

        // 遍历所有月份
        System.out.println("\n所有月份:");
        for (Month month : Month.values()) {
            System.out.printf("%s: %d月, %d天%n", 
                month, month.getNumber(), month.getDays());
        }

        // 通过数字获取月份
        Month april = Month.getByNumber(4);
        System.out.println("\n数字4对应的月份: " + april.getChineseName());

        // 使用Color枚举
        System.out.println("\n=== 颜色枚举示例 ===");
        Color favoriteColor = Color.BLUE;
        System.out.println("我最喜欢的颜色: " + favoriteColor);
        System.out.println("颜色代码: " + favoriteColor.getCode());

        // 检查枚举是否包含某个值
        boolean hasYellow = Arrays.asList(Color.values()).contains(Color.YELLOW);
        System.out.println("是否包含黄色: " + hasYellow);
    }
}
    