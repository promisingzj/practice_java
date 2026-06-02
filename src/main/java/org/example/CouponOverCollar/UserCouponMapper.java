package org.example.CouponOverCollar;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserCouponMapper {
    // 新增用户领取记录
    int insert(UserCoupon userCoupon);
}