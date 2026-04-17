package com.example.entity;

import java.math.BigDecimal;

public class GarbageWeight {

    private Integer id;
    private Integer userId;
    private String userName;
    private BigDecimal dryWeight;
    private BigDecimal wetWeight;
    private BigDecimal recyclableWeight;
    private BigDecimal totalWeight;
    private String createTime;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public BigDecimal getDryWeight() {
        return dryWeight;
    }

    public void setDryWeight(BigDecimal dryWeight) {
        this.dryWeight = dryWeight;
    }

    public BigDecimal getWetWeight() {
        return wetWeight;
    }

    public void setWetWeight(BigDecimal wetWeight) {
        this.wetWeight = wetWeight;
    }

    public BigDecimal getRecyclableWeight() {
        return recyclableWeight;
    }

    public void setRecyclableWeight(BigDecimal recyclableWeight) {
        this.recyclableWeight = recyclableWeight;
    }

    public BigDecimal getTotalWeight() {
        return totalWeight;
    }

    public void setTotalWeight(BigDecimal totalWeight) {
        this.totalWeight = totalWeight;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }
}