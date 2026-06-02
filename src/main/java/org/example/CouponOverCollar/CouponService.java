package org.example.CouponOverCollar;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class CouponService {

    @Resource
    private CouponMapper couponMapper;

    @Resource
    private UserCouponMapper userCouponMapper;

    /**
     * 领取优惠券（无版本号的乐观锁实现）
     */
    public String receiveCoupon(Long userId, Long couponId) {
        // 1. 查询优惠券当前状态（已领取数量、总数量）
        Coupon coupon = couponMapper.selectById(couponId);
        if (coupon == null) {
            return "优惠券不存在";
        }

        int total = coupon.getTotal();
        int received = coupon.getReceived();

        // 2. 先判断库存是否充足（初步过滤，减少无效更新）
        if (received >= total) {
            return "优惠券已领完";
        }

        // 3. 乐观锁更新：仅当“已领取数量 < 总数量”且“当前已领取数量未被修改”时，才允许+1
        // 关键SQL：用received作为条件，替代版本号
        int updateRows = couponMapper.incrementReceived(
            couponId, 
            received,  // 原始已领取数量（用于判断是否被其他线程修改）
            total      // 总数量（确保不超发）
        );

        // 4. 更新成功：新增用户优惠券关联记录
        if (updateRows > 0) {
            try {
                UserCoupon userCoupon = new UserCoupon();
                userCoupon.setUserId(userId);
                userCoupon.setCouponId(couponId);
                userCouponMapper.insert(userCoupon);
                return "领取成功";
            } catch (DuplicateKeyException e) {
                // 处理用户重复领取（根据uk_user_coupon唯一索引）
                return "您已领取过该优惠券";
            }
        } else {
            // 更新失败：说明并发冲突（已被其他线程修改）
            return "领取失败，请重试";
        }
    }
}