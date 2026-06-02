




















































































package org.example;

import org.example.CouponOverCollar.CouponService;
import org.example.Oversold.Product;
import org.example.Oversold.ProductMapper;
import org.example.Oversold.ProductService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableScheduling;

import javax.annotation.Resource;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * 1.多线程
 * 2.lock4j锁和synchronized和读写锁ReentrantReadWriteLock和可重入锁锁ReentrantLock和邮戳锁stamplock
 * 3.设计模式(工厂设计模式,策略模式,建造者模式)
 */
@EnableScheduling
@SpringBootApplication
@EnableAspectJAutoProxy(exposeProxy = true)
public class Main implements CommandLineRunner {
//public class Main {

    @Resource
    private ProductService productService;
    @Resource
    private ProductMapper productMapper;


    @Resource
    private CouponService couponService;


    public static void main(String[] args)  {
        SpringApplication.run(Main.class, args);
        System.out.println("args = " + args);
        System.out.println("productService = 我干你老母");
    }

    @Override
    public void run(String... args) throws Exception {
        // 商品ID=1
        Long productId = 1L;
        // 模拟20个用户并发抢购
        ExecutorService executor = Executors.newFixedThreadPool(20);

        for (int i = 0; i < 2000; i++) {
            executor.submit(() -> productService.seckill(productId));
        }
        executor.shutdown();
        // 等待所有任务完成
        executor.awaitTermination(1,  java.util.concurrent.TimeUnit.MINUTES);

        // 输出最终库存
        Product finalProduct = productMapper.selectById(productId);
        System.out.println("\n抢购结束，最终库存：" + finalProduct.getStock());
    }

//    @Override
//    public void run(String... args) throws Exception {
//        // 模拟200个用户抢100张优惠券
//        Long couponId = 1L; // 优惠券ID（对应初始化的测试数据）
//        ExecutorService executor = Executors.newFixedThreadPool(20); // 20个并发线程
//
//        for (int i = 1; i <= 20000; i++) {
//            Long userId = (long) i; // 模拟不同用户ID
//            executor.submit(() -> {
//                String result = couponService.receiveCoupon(userId, couponId);
//                System.out.println("用户" + userId + "：" + result);
//            });
//        }
//
//        executor.shutdown();
//        executor.awaitTermination(1,  java.util.concurrent.TimeUnit.MINUTES);
//        System.out.println("测试结束");
//    }
}
