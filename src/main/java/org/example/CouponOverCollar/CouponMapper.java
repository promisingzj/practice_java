package org.example.CouponOverCollar;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface CouponMapper {
    // 根据ID查询优惠券
    Coupon selectById(@Param("id") Long id);

    // 乐观锁更新：已领取数量+1（核心方法）
    int incrementReceived(
            @Param("couponId") Long couponId,
            @Param("currentReceived") Integer currentReceived,  // 查询时的已领取数量
            @Param("total") Integer total                       // 总数量（用于校验是否超发）
    );
}