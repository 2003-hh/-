package com.teachdemo.ecommerce.repository;

import com.teachdemo.ecommerce.entity.ProductPromotion;
import java.util.Collection;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface ProductPromotionRepository {

    List<ProductPromotion> findByProductIdInAndActiveTrue(@Param("productIds") Collection<Long> productIds);
}
