package com.teachdemo.ecommerce.service;

import com.teachdemo.ecommerce.dto.order.OrderItemResponse;
import com.teachdemo.ecommerce.dto.order.OrderResponse;
import com.teachdemo.ecommerce.entity.OrderEntity;
import com.teachdemo.ecommerce.repository.OrderItemRepository;
import com.teachdemo.ecommerce.repository.OrderRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

/** 校验订单归属，返回订单状态、金额和商品明细。 */
@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    public OrderService(OrderRepository orderRepository,
                        OrderItemRepository orderItemRepository) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
    }

    public OrderResponse getOrder(String orderNo, String currentUserId) {
        OrderEntity order = findOwnedOrder(orderNo, currentUserId);
        List<OrderItemResponse> items = orderItemRepository.findByOrderEntity(order).stream()
            .map(item -> new OrderItemResponse(item.getProductId(), item.getProductName(), item.getQuantity(), item.getUnitPrice()))
            .collect(Collectors.toList());
        return new OrderResponse(order.getOrderNo(), order.getCustomerName(), order.getStatus(), order.getPaymentStatus(),
            order.getTotalAmount(), order.getCreatedAt(), order.getUserId(), order.getShippedAt(),
            order.getDeliveredAt(), order.getHasAfterSaleRequest(), order.getCancelAllowed(), items);
    }

    private OrderEntity findOwnedOrder(String orderNo, String currentUserId) {
        OrderEntity order = orderRepository.findByOrderNo(orderNo)
            .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderNo));
        // 课程重点：订单号只用于定位业务对象，授权必须由可信 Runtime Context 身份决定。
        if (!order.getUserId().equals(currentUserId)) {
            throw BusinessException.forbidden("ORDER_ACCESS_DENIED", "只能访问或处理当前用户自己的订单");
        }
        return order;
    }
}
