package org.example.Oversold;

import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

@Service
public class ProductService {

    @Resource
    private ProductMapper productMapper;

    /**
     * 抢购商品（乐观锁实现）
     * @param productId 商品ID
     * @return 抢购结果
     */
//    @Transactional
    public boolean seckill(Long productId) {
        // 1. 查询商品当前库存和版本号
        Product product = productMapper.selectById(productId);
        if (product == null) {
            System.out.println(Thread.currentThread().getName() + "：商品不存在");
            return false;
        }

        int currentStock = product.getStock();
        int currentVersion = product.getVersion();
        System.out.println(Thread.currentThread().getName() + "：当前库存=" + currentStock + "，版本号=" + currentVersion);

        // 2. 检查库存是否充足
        if (currentStock <= 0) {
            System.out.println(Thread.currentThread().getName() + "：库存不足，抢购失败");
            return false;
        }

        // 3. 模拟网络延迟（放大并发问题）
        try {
            TimeUnit.MILLISECONDS.sleep(50);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }

        // 4. 乐观锁更新：扣减库存并校验版本号
        int rows = productMapper.updateStockWithVersion(productId, currentVersion);

        // 5. 判断更新是否成功（受影响行数为1则成功）
        if (rows == 1) {
            System.out.println(Thread.currentThread().getName() + "：抢购成功，剩余库存=" + (currentStock - 1));
            return true;
        } else {
            // 更新失败：说明版本号已被其他线程修改，需重试或提示失败
            System.out.println(Thread.currentThread().getName() + "：抢购失败，数据已被修改，重试中...");
            // 递归重试（实际场景可限制重试次数，避免栈溢出）
            if (product.getStock() > 0) { // 库存仍充足时重试
                return seckill(productId);
            } else {
                return false;
            }
        }
    }
}