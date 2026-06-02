package org.example.Oversold;

import lombok.Data;

@Data
public class Product {
    private Long id;
    private String name;
    private Integer stock; // 库存
    private Integer version; // 版本号（用于乐观锁）
}