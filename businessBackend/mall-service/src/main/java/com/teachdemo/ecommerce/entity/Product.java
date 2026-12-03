package com.teachdemo.ecommerce.entity;

import java.math.BigDecimal;

public class Product {

    private Long id;

    private String code;

    private String name;

    private String category;

    private String description;

    private BigDecimal price;

    private Integer stock;

    private String highlights;

    private Boolean active;

    private Boolean returnable;

    private String afterSaleLimit;

    private String scenarioTags;

    protected Product() {
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Integer getStock() {
        return stock;
    }

    public String getHighlights() {
        return highlights;
    }

    public Boolean getActive() {
        return active;
    }

    public Boolean getReturnable() {
        return returnable;
    }

    public String getAfterSaleLimit() {
        return afterSaleLimit;
    }

    public String getScenarioTags() {
        return scenarioTags;
    }
}
