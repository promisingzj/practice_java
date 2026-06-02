package org.example.lock4jcontorller;

import com.baomidou.lock.DefaultLockKeyBuilder;
import lombok.extern.slf4j.Slf4j;
import org.aopalliance.intercept.MethodInvocation;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.stereotype.Component;

//自定义锁key生成器
@Component
@Slf4j
public class CustomKeyBuilder extends DefaultLockKeyBuilder {


    public CustomKeyBuilder(BeanFactory beanFactory) {
        super(beanFactory);
    }

    @Override
    public String buildKey(MethodInvocation invocation, String[] definitionKeys) {
        // 获取方法签名（类名+方法名）
        String className = invocation.getMethod().getDeclaringClass().getName();
        String methodName = invocation.getMethod().getName();

        // 获取方法参数
        Object[] args = invocation.getArguments();


        // 自定义Key生成逻辑（示例：类名+方法名+参数哈希值）
//        return String.format("%s:%s:%s",
//                className,
//                methodName,
//                Arrays.deepHashCode(args));
        return String.format("%s:%s:%s",
                2,
                3,
               5);
    }
}