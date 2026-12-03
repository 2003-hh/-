package com.teachdemo.ecommerce.repository;

import com.teachdemo.ecommerce.entity.OrderEntity;
import com.teachdemo.ecommerce.entity.OrderItem;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface OrderItemRepository {

    List<OrderItem> findByOrderEntity(@Param("orderEntity") OrderEntity orderEntity);
}
