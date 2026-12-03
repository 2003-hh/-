package com.teachdemo.ecommerce.entity;

public class UserProfile {

    private Long id;

    private String userId;

    private String nickname;

    private String mobile;

    private String memberLevel;

    private String riskLevel;

    protected UserProfile() {
    }

    public UserProfile(String userId, String nickname, String mobile, String memberLevel, String riskLevel) {
        this.userId = userId;
        this.nickname = nickname;
        this.mobile = mobile;
        this.memberLevel = memberLevel;
        this.riskLevel = riskLevel;
    }

    public Long getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public String getNickname() {
        return nickname;
    }

    public String getMobile() {
        return mobile;
    }

    public String getMemberLevel() {
        return memberLevel;
    }

    public String getRiskLevel() {
        return riskLevel;
    }
}
