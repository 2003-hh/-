package com.teachdemo.ecommerce.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OrderEntity {

    private Long id;

    private String orderNo;

    private String customerName;

    private String status;

    private String paymentStatus;

    private BigDecimal totalAmount;

    private LocalDateTime createdAt;

    private String userId;

    private LocalDateTime shippedAt;

    private LocalDateTime deliveredAt;

    private Boolean hasAfterSaleRequest;

    private Boolean cancelAllowed;

    private String fulfillmentStatus;

    private String logisticsNo;

    private LocalDateTime paidAt;

    protected OrderEntity() {
    }

    public Long getId() {
        return id;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getStatus() {
        return status;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getUserId() {
        return userId;
    }

    public LocalDateTime getShippedAt() {
        return shippedAt;
    }

    public LocalDateTime getDeliveredAt() {
        return deliveredAt;
    }

    public Boolean getHasAfterSaleRequest() {
        return hasAfterSaleRequest;
    }

    public Boolean getCancelAllowed() {
        return cancelAllowed;
    }

    public String getFulfillmentStatus() {
        if (fulfillmentStatus != null) {
            return fulfillmentStatus;
        }
        if ("SHIPPED".equals(status)) {
            return "SHIPPED";
        }
        if ("DELIVERED".equals(status) || "SIGNED".equals(status) || "COMPLETED".equals(status)) {
            return "DELIVERED";
        }
        return "UNSHIPPED";
    }

    public String getLogisticsNo() {
        return logisticsNo;
    }

    public LocalDateTime getPaidAt() {
        return paidAt;
    }
}
