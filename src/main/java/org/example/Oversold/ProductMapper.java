package org.example.Oversold;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ProductMapper {
    // 查询商品库存和版本号
    Product selectById(Long id);

    // 乐观锁更新库存：仅当版本号匹配时才扣减库存，并自动递增版本号
    int updateStockWithVersion(@Param("id") Long id, @Param("version") Integer version);
}