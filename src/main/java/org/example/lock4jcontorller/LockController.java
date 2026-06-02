package org.example.lock4jcontorller;

import com.baomidou.lock.annotation.Lock4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/lock")
public class LockController {


    /**
     *
     * @return
     */
// name	需要锁住的key名称
//executor	lock 执行器，可以使用该参数自定义设置
//keys	需要锁住的keys名称，可以是多个
//expire	锁过期时间，主要是用来防止死锁
//acquireTimeout	可以理解为排队等待时长，超过这个时长就退出排队，并排除获取锁超时异常
//autoRelease	是否自动释放锁，默认为true
    @GetMapping
    @Lock4j(keys = {"#key"}, acquireTimeout = 1000, expire = 6000)
// @SneakyThrows
    public R testLock() throws InterruptedException {
        Thread.sleep(10000);
// keys = {"#key"}
        return R.success("1");
    }
}