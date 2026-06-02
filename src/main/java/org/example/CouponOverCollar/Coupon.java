package org.example.CouponOverCollar;

import lombok.Data;

@Data
public class Coupon {
    private Long id;
    private String couponName;
    private Integer total;       // 总数量
    private Integer received;    // 已领取数量
}   