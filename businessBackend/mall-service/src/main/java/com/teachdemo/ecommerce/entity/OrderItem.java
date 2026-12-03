package com.teachdemo.ecommerce.entity;

import java.math.BigDecimal;

public class OrderItem {

    private Long id;

    private OrderEntity orderEntity;

    private Long productId;

    private String productName;

    private Integer quantity;

    private BigDecimal unitPrice;

    protected OrderItem() {
    }

    public Long getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }
}
