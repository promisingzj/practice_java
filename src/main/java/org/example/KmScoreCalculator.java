package org.example;

import java.util.ArrayList;
import java.util.List;

// 定义区间得分规则类
class ScoreRule {
    private double minKm;   // 最小公里数
    private double maxKm;   // 最大公里数
    private int score;      // 对应得分

    public ScoreRule(double minKm, double maxKm, int score) {
        this.minKm = minKm;
        this.maxKm = maxKm;
        this.score = score;
    }

    // 判断当前公里数是否在区间内
    public boolean isInRange(double km) {
        // 包含最小值和最大值，注意处理浮点数精度问题
        return km >= minKm - 0.0001 && km <= maxKm + 0.0001;
    }

    public int isInRangeRate(double km) {
        // 包含最小值和最大值，注意处理浮点数精度问题
         if(km >= minKm - 0.0001 && km <= maxKm + 0.0001){
            return score;
        }else {
             return 0;
         }
    }

    public int getScore() {
        return score;
    }
}

public class KmScoreCalculator {
    public static void main(String[] args) {
        // 公里数集合
        List<Double> kmList = new ArrayList<>();
        kmList.add(20.0);
        kmList.add(2.0);
        kmList.add(3.0);
        kmList.add(4.0);
        kmList.add(5.0);
        kmList.add(15.0);

        // 得分规则集合
        List<ScoreRule> rules = new ArrayList<>();
        rules.add(new ScoreRule(0, 10, 10));
        rules.add(new ScoreRule(10, 20, 20));
        rules.add(new ScoreRule(20, 30, 40));
        rules.add(new ScoreRule(30, 40, 50));
        rules.add(new ScoreRule(40, 50, 100));

        // 计算总得分
        int totalScore = 0;
        
        // 遍历每个公里数
        for (double km : kmList) {
            int score = 0;
            // 查找匹配的规则
            for (ScoreRule rule : rules) {
                if (rule.isInRange(km)) {
                    score = rule.getScore();
                    break;  // 找到匹配规则就退出
                }
            }
            // 累加得分
            totalScore += score;
            System.out.printf("公里数: %.1fkm → 得分: %d分%n", km, score);
        }

        System.out.println("=================================");
        System.out.printf("总得分: %d分%n", totalScore);
    }
}
