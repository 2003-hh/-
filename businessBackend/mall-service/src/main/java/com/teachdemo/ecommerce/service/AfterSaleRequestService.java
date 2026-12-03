package com.teachdemo.ecommerce.service;

import com.teachdemo.ecommerce.dto.aftersale.AfterSaleRequestResponse;
import com.teachdemo.ecommerce.entity.AfterSaleRequest;
import com.teachdemo.ecommerce.repository.AfterSaleRequestRepository;
import com.teachdemo.ecommerce.repository.OrderRepository;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/** 校验订单归属，查询该订单已有的售后申请。 */
@Service
public class AfterSaleRequestService {

    private final AfterSaleRequestRepository afterSaleRequestRepository;
    private final OrderRepository orderRepository;

    public AfterSaleRequestService(AfterSaleRequestRepository afterSaleRequestRepository,
                                   OrderRepository orderRepository) {
        this.afterSaleRequestRepository = afterSaleRequestRepository;
        this.orderRepository = orderRepository;
    }

    public List<AfterSaleRequestResponse> listByOrderNo(String orderNo, String currentUserId) {
        var order = orderRepository.findByOrderNo(orderNo)
            .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderNo));
        assertOrderOwner(order.getUserId(), currentUserId);
        return afterSaleRequestRepository.findByOrderNo(orderNo).stream()
            .map(this::toResponse)
            .collect(Collectors.toList());
    }

    private void assertOrderOwner(String orderUserId, String currentUserId) {
        if (!StringUtils.hasText(currentUserId) || !Objects.equals(orderUserId, currentUserId)) {
            throw BusinessException.forbidden("ORDER_ACCESS_DENIED", "只能访问或处理当前用户自己的订单");
        }
    }

    private AfterSaleRequestResponse toResponse(AfterSaleRequest request) {
        return new AfterSaleRequestResponse(request.getRequestId(), request.getOrderNo(), request.getUserId(),
            request.getRequestType(), request.getReason(), request.getStatus(), request.getApprovalId(),
            request.getCreatedAt(), request.getUpdatedAt(), request.getHandlingNote());
    }
}
