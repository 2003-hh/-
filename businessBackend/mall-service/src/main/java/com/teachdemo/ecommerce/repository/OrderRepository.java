package com.teachdemo.ecommerce.repository;

import com.teachdemo.ecommerce.entity.OrderEntity;
import java.util.List;
import java.util.Optional;
import org.apache.ibatis.annotations.Param;

public interface OrderRepository {

    Optional<OrderEntity> findByOrderNo(@Param("orderNo") String orderNo);

    List<OrderEntity> findByUserIdOrderByCreatedAtDesc(@Param("userId") String userId);
}
