package org.example;

import java.util.ArrayList;
import java.util.List;

// 学生类
class Student {
    private Integer id;       // 学生ID
    private Integer pass;     // 成绩（pass字段）

    // 构造器、getter、setter
    public Student(Integer id, Integer pass) {
        this.id = id;
        this.pass = pass;
    }

    public Integer getId() { return id; }
    public Integer getPass() { return pass; }
}

// 班级类（用于保存学生ID和及格标识）
class Class {
    private List<StudentStatus> studentStatusList = new ArrayList<>();

    // 内部类：保存单个学生的状态
    public static class StudentStatus {
        private Integer studentId;  // 学生ID
        private Integer ispass;     // 及格标识（1=及格）

        public StudentStatus(Integer studentId, Integer ispass) {
            this.studentId = studentId;
            this.ispass = ispass;
        }

        // getter、setter（可选）
    }

    // 添加学生状态到班级
    public void addStudentStatus(StudentStatus status) {
        studentStatusList.add(status);
    }

    // 获取班级中所有学生的状态（可选）
    public List<StudentStatus> getStudentStatusList() {
        return studentStatusList;
    }
}