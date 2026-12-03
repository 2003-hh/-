package com.teachdemo.ecommerce.entity;

import java.time.LocalDateTime;

public class AfterSaleRequest {

    private Long id;

    private String requestId;

    private String orderNo;

    private String userId;

    private String requestType;

    private String reason;

    private String status;

    private String approvalId;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private String handlingNote;

    protected AfterSaleRequest() {
    }

    public String getRequestId() {
        return requestId;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public String getUserId() {
        return userId;
    }

    public String getRequestType() {
        return requestType;
    }

    public String getReason() {
        return reason;
    }

    public String getStatus() {
        return status;
    }

    public String getApprovalId() {
        return approvalId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public String getHandlingNote() {
        return handlingNote;
    }
}
