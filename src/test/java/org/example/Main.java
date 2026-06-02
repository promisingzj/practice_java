package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // 示例学生列表（可替换为实际数据）
        List<Student> studentList = new ArrayList<>();
        studentList.add(new Student(1, 60));  // 及格
        studentList.add(new Student(2, 70));  // 及格
        studentList.add(new Student(3, 80));  // 及格
        // studentList.add(new Student(4, 50)); // 若添加此学生（不及格），则不满足全及格条件

        // 1. 检查是否所有学生成绩都≥60分
        boolean allPass = true;
        for (Student student : studentList) {
            // 处理成绩可能为null的情况（避免空指针）
            Integer pass = student.getPass();
            if (pass == null || pass < 60) {
                allPass = false;
                break;  // 只要有一个不及格，直接退出循环
            }
        }

        // 2. 若全及格，则保存到Class类中
        if (allPass) {
            Class clazz = new Class();  // 注意：Class是关键字，这里用clazz作为变量名
            for (Student student : studentList) {
                // 保存学生ID和ispass=1
                Class.StudentStatus status = new Class.StudentStatus(student.getId(), 1);
                clazz.addStudentStatus(status);
            }

            // 打印结果（验证用）
            System.out.println("所有学生均及格，已保存状态：");
            for (Class.StudentStatus status : clazz.getStudentStatusList()) {
//                System.out.println("学生ID：" + status.studentId + "，是否及格：" + status.ispass);
            }
        } else {
            System.out.println("存在学生不及格，不保存状态");
        }
    }
}