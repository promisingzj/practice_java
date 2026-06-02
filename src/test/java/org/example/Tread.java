package org.example;

import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@SpringBootTest
public class Tread {
//    @Resource(name = "taskExecutor")
//    private ThreadPoolTaskExecutor taskExecutor;

//    @Autowired
//    StringRedisTemplate redisTemplate;


    public final int a = 0;
    @Test
    public void test4232423223322() {

        System.out.println(new Date());

    }

    @Test
    public void test42324232223322() {

       int  a=0x22;
       if (a==34    ){
           System.out.println("0x22是多少");
       }

    }


    @Test
    public void test42324233322() {

        Integer a = 10;
        BigDecimal b= new BigDecimal(1);
        int i = b.compareTo(new BigDecimal(a));
        System.out.println(i);
        if (i<0){
            System.out.println("傻逼东西程序");
        }

    }
    @Test
    public void test423242322() {

        int a = 10 *20/2*100;
        System.out.println(a);
        //我需要5和100先乘
     double f=2.0/3*100;
        System.out.println("f:"+f);

        double b=10*20/(2*100);
        System.out.println(b);
        System.out.println("1");
        System.out.println("2");
        System.out.println("3");
        System.out.println("4");
        System.out.println("5");
        System.out.println("6");
        System.out.println("67");
        System.out.println("14");
        System.out.println("中我可");
    }

    @Test
    public void test43242322() {
       List<Integer> list=new ArrayList<>();
       if (ObjectUtils.isNotEmpty(list)){
           Integer i = list.get(0);
           System.out.println(i);
       }
        System.out.println("中我可");
    }
    @Test
    public void test43242() {
       int  c=1;
       Long e=1L;
        System.out.println(Long.valueOf(c).equals(e));
    }
    @Test
    public void test() {
        int a=1;
        if (a==0){
            System.out.println("hello world");
        }else if (a==1){
            System.out.println("小米");
        }else if (a==1){
            System.out.println("xioamonm");
        }

        System.out.println("小明");
    }
    @Test
    public void test1234() {
        int a=1;
        if (a>2 || a<10){
            System.out.println("hello world");
        }else if (a==1) {
            System.out.println("小米");
        }

        System.out.println("小明");
    }
    @Test
    public void test22(){
        List<Long> longList = List.of(1L, 2L, 3L, 4L, 5L, 6L, 7L, 8L, 9L, 10L);
        // 定义标记变量，默认表示需要执行打印
        boolean needPrint = false;

        if (ObjectUtils.isNotEmpty(longList)) {
            Optional<Long> first = longList.stream().filter(aLong -> aLong.equals(20L)).findFirst();
            if (!first.isPresent()) {
                // 当过滤后没有找到元素时，设置标记为true
                needPrint = true;
                return;
            }
        } else {
            // 集合为空时也需要执行打印
            needPrint = true;
        }

        // 根据标记判断是否执行打印
        if (needPrint) {
            System.out.println("集合为空");
        }
    }
//    @Test
//    public void testThreadPool() {
//        taskExecutor.execute(
//                () -> {
//                    System.out.println(Thread.currentThread().getName());
//                }
//        );
//    }

    @Test
    public void testThreadPool23() {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        boolean contains = list.contains(1);
        System.out.println(contains);
    }

    @Test
    public void testThreadPool2() {
        //写一个Long类型得集合\
        List<Long> longList = List.of(1L, 2L, 3L, 4L, 5L, 6L, 7L, 8L, 9L, 10L);
        String collect = longList.stream().map(String::valueOf).collect(Collectors.joining());
        System.out.println( collect);
        Integer q = 1;
        System.out.println(longList.contains(q.longValue()));
    }

//    @Test
//    public void testThreadPoo1l2() {
//        int a = 1;
//        Object b = 1;
//        System.out.println(a == (Integer) b);
////         redisTemplate.opsForValue().set("aa","sdad",20l);
//        redisTemplate.opsForValue().set("aa", "sdad", 20L, TimeUnit.SECONDS);
//        System.out.println(redisTemplate.getExpire("aa"));
//
//
//    }


    @Test
    public void testThreadPoo11l2() {
        List<User> users = new ArrayList<>();
        users.add(new User(1l, 23, "小米"));
        users.add(new User(2l, 23, "cdssa"));
        users.add(new User(4l, 23, "gfghd"));
        users.add(new User(6l, 23, "erew"));
        User user = users.get(2);
        user.setName("周恩来");
        for (User user1 : users) {
            System.out.println(user1.toString());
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

        public Long getId() {
            return id;
        }

        public int getAge() {
            return age;
        }

        public String getName() {
            return name;
        }


        public void setName(String name) {
            this.name = name;
        }

        public void setAge(int age) {
            this.age = age;
        }

        public void setId(Long id) {
            this.id = id;
        }

        @Override
        public String toString() {
            return "User{" +
                    "id=" + id +
                    ", age=" + age +
                    ", name='" + name + '\'' +
                    '}';
        }
    }


    // 源对象（id为Integer类型）
    class Source {
        private Integer id;

        // getter/setter
        public Integer getId() {
            return id;
        }

        public void setId(Integer id) {
            this.id = id;
        }
    }

    // 目标对象（id为Long类型）
    class Target {
        private Long id;

        // getter/setter
        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        //重写toString()方法
        @Override
        public String toString() {
            return "Target{" +
                    "id=" + id +
                    '}';
        }
    }


    @Test
    public void testThreadPoo111l2() throws Exception {
        // 拷贝时可能抛出异常
        Source source = new Source();
        Integer a = 123454;
        int b = 123454;
        System.out.println(a == b);
//        source.setId(a);
//        Target target = new Target();
//        BeanUtils.copyProperties(source, target); // 可能抛出ConversionException
//        System.out.println( target.toString());
    }

    @Test
    public void testThreadPoo111wel2() throws Exception {
        int a = 0;
        int count = 0;
        // 无限循环
        while (true) {
            count++;

            // if 判断：当count为偶数时跳过后续操作
            if (count % 2 == 0) {
//                System.out.println("count是偶数：" + count + "，执行continue跳过本次循环剩余部分");
                Thread.sleep(1000);
                continue; // 跳过循环体中剩余的代码，直接进入下一次循环
            }
//             a++;
            // 只有当count是奇数时才会执行以下代码
            System.out.println("count是奇数：" + count + "，继续执行循环体剩余部分");

            // 为了避免无限循环，设置退出条件
            if (count >= 20) {
                System.out.println("达到退出条件，跳出循环");
                break;
            }
        }
    }

    @Test
    public void testThreadPoo111wesdsdl2() throws Exception {
        List<Long> lists = new ArrayList<>();
        lists.add(1L);
        lists.add(2L);
        lists.add(3L);
        lists.add(4L);
        List<Long> collect = lists.stream().filter(aLong -> aLong > 2).collect(Collectors.toList());
        System.out.println(collect);
        Optional<Long> first = lists.stream().filter(aLong -> aLong > 10).findFirst();
        System.out.println(first.isPresent());

        if (first.isPresent()) {
            System.out.println(first.get());
        }
    }

    @Test
    public void testThreadPoo111wesdsdl3() throws Exception {
        String[] array = {"Hello", "World", "Java"};
        String result = String.join("", array); // 以空格分隔
String.join("ooo", array);
        System.out.println(result);
    }


}
