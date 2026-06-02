package org.example;

import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
@SpringBootTest
public class UserMapExample {
    public static void main(String[] args) {
        // 创建用户集合
        List<User> userList = new ArrayList<>();
        userList.add(new User(1L, 25, "张三"));
        userList.add(new User(2L, 30, "李四"));
        userList.add(new User(3L, 28, "王五"));
        
        // 使用Stream流将id和age转换为Map<id, age>
        Map<Long, Integer> idToAgeMap = userList.stream()
                // 第一个参数：键的提取器（id）
                .collect(Collectors.toMap(
                    User::getId,   // 以id作为键
                    User::getAge   // 以age作为值
                ));
        
        // 打印结果
        idToAgeMap.forEach((id, age) -> 
            System.out.println("id: " + id + ", age: " + age)
        );
    }


}



// User类定义
class User {
    private Long id;
    private int age;
    private String name;
    
    public User(Long id, int age, String name) {
        this.id = id;
        this.age = age;
        this.name = name;
    }
    
    public Long getId() { return id; }
    public int getAge() { return age; }
    public String getName() { return name; }
}
