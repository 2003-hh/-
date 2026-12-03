package com.teachdemo.ecommerce.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ProductPromotion {

    private Long id;

    private Long productId;

    private String promotionName;

    private String promotionType;

    private String discountSummary;

    private BigDecimal promotionPrice;

    private String requiredMemberLevel;

    private String conditionSummary;

    private LocalDateTime startAt;

    private LocalDateTime endAt;

    protected ProductPromotion() {
    }

    public Long getId() {
        return id;
    }

    public Long getProductId() {
        return productId;
    }

    public String getPromotionName() {
        return promotionName;
    }

    public String getPromotionType() {
        return promotionType;
    }

    public String getDiscountSummary() {
        return discountSummary;
    }

    public BigDecimal getPromotionPrice() {
        return promotionPrice;
    }

    public String getRequiredMemberLevel() {
        return requiredMemberLevel;
    }

    public String getConditionSummary() {
        return conditionSummary;
    }

    public LocalDateTime getStartAt() {
        return startAt;
    }

    public LocalDateTime getEndAt() {
        return endAt;
    }
}
