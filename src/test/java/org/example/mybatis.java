package org.example;

import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import lombok.Data;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@SpringBootTest
public class mybatis {
    @Data
    class Student1 {
        private String name;

        public Student1(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        @Override
        public String toString() {
            return name;
        }
    }
    @Test
    public void test() {
        System.out.println("hello world");
        //写一个

        // 创建学生列表
        List<Student> students = Arrays.asList(
                new Student("张三", 18, "高四", 85.5),
                new Student("李四", 17, "高四", 92.0),
                new Student("王五", 18, "高三", 78.5),
                new Student("赵六", 17, "高六", 88.0),
                new Student("钱七", 16, "高五", 95.0),
                new Student("孙八", 16, "高一", 82.5)
        );

        // 1. 基础分组：按年级分组
        Map<String, List<Student>> studentsByGrade =
                students.stream()
                        .collect(Collectors.groupingBy(Student::getGrade));

//        Map<String, Student> collect = students.stream().collect(Collectors.toMap(Student::getGrade, a -> a));
//        System.out.println(collect);

        System.out.println("1. 按年级分组：");
        studentsByGrade.forEach((grade, list) ->
                System.out.println(grade + ": " + list));
    }
    //写一个student的类部类
    @Data
    static class Student{
        public Student(String name, int age, String grade, double score) {
            this.name = name;
            this.age = age;
            this.grade = grade;
            this.score = score;
        }
        private String name;
        private int age;
        private String grade;
        private double score;
    }

    @Test
    public void test1() {
        Student student=new Student("小米",14,"二年级",23.0);
        List<String> list=new ArrayList<>();
        list.add("锡铅合金");
        int i=0;
        if (student!=null){
        i++;
    } else if (ObjectUtils.isNotEmpty(list)) {
            i++;
        } else  {
            i=i+3;

        }
        System.out.println("i="+ i);
    }
    // 学生类定义
    @Test
        public  void main() {
            // 创建嵌套列表示例
            List<Student1> class1 = Arrays.asList(
                    new Student1("张三"),
                    new Student1("李四")
            );

            List<Student1> class2 = Arrays.asList(
                    new Student1("王五"),
                    new Student1("赵六")
            );

            List<List<Student1>> allClasses = Arrays.asList(class1, class2);

            // 将 List<List<Student>> 转换为 List<Student>
            List<Student1> allStudents = allClasses.stream()
                    // 扁平化：将每个子列表转换为流，再合并为一个流
                    .flatMap(List::stream)
                    // 收集为 List
                    .collect(Collectors.toList());

            // 输出结果
            System.out.println("扁平化后的学生列表：");
            allStudents.forEach(student -> System.out.println(student.getName()));
        }

        @Test
    public void test2() {
            int a=13;
            System.out.println(String.valueOf(a).charAt(1) != '3');
            Integer b=2;
            System.out.println( b.equals(2));

        }




}
