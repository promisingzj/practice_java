package org.example.TransactionalTest;


import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 传播行为	是否创建新事务	对外部事务的依赖	异常影响范围	典型场景
 * REQUIRED	否（若存在）	完全依赖	整个事务链回滚	常规业务操作
 * REQUIRES_NEW	是	独立	仅当前事务回滚	日志、审计等需要独立提交操作
 * NESTED	否（使用保存点）	部分依赖	仅嵌套部分回滚，外层可选择	批量处理中允许部分失败
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;


    // 案例1：REQUIRED传播行为
    @Override
    @Transactional(propagation = Propagation.REQUIRED)
    public void createUserWithRequired(User user) {
        userRepository.save(user);
        // 调用REQUIRES_NEW传播行为的方法
        UserService self = (UserService) AopContext.currentProxy();
        self.createUserWithRequiresNew(new User("child", "child@example.com"));
        // 抛出异常，测试事务回滚
        throw new RuntimeException("Force rollback");
    }

    // 案例2：REQUIRES_NEW传播行为
    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void createUserWithRequiresNew(User user) {
        userRepository.save(user);
    }

    // 案例3：NESTED传播行为
    @Override
    @Transactional(propagation = Propagation.REQUIRED)
    public void createUserWithNested(User user) {
        userRepository.save(user);
        // 调用NESTED传播行为的方法
        try {
            UserService self = (UserService) AopContext.currentProxy();
            self.performNestedOperation(new User("nested", "nested@example.com"));
        } catch (Exception e) {
            System.out.println("Nested transaction rolled back, but main transaction continues");
//            throw new RuntimeException("Main transaction rollback", e); // 重新抛出异常
        }
        // 主事务提交
    }
    @Transactional(propagation = Propagation.SUPPORTS)
    public void performNestedOperation(User user) {
        userRepository.save(user);
        throw new RuntimeException("Nested transaction rollback");
    }

    @Override
    public User findUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }
}       