package com.gym.models;

import java.math.BigDecimal;

public class Membership {
    private Integer membershipId;
    private String type;
    private String description;
    private BigDecimal cost;
    private Integer memberId;

    public Membership() {}

    public Membership(Integer membershipId, String type, String description, BigDecimal cost, Integer memberId) {
        this.membershipId = membershipId;
        this.type = type;
        this.description = description;
        this.cost = cost;
        this.memberId = memberId;
    }

    public Integer getMembershipId() { return membershipId; }
    public void setMembershipId(Integer membershipId) { this.membershipId = membershipId; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public java.math.BigDecimal getCost() { return cost; }
    public void setCost(java.math.BigDecimal cost) { this.cost = cost; }
    public Integer getMemberId() { return memberId; }
    public void setMemberId(Integer memberId) { this.memberId = memberId; }

    @Override
    public String toString() {
        return "Membership{id=" + membershipId + ", type='" + type + "', cost=" + cost + ", memberId=" + memberId + "}";
    }
}
