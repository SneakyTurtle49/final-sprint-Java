package com.gym.models;

import java.math.BigDecimal;

public class Merch {
    private Integer merchId;
    private String name;
    private String type;
    private BigDecimal price;
    private Integer quantityInStock;

    public Merch() {}

    public Merch(Integer merchId, String name, String type, BigDecimal price, Integer quantityInStock) {
        this.merchId = merchId;
        this.name = name;
        this.type = type;
        this.price = price;
        this.quantityInStock = quantityInStock;
    }

    public Integer getMerchId() { return merchId; }
    public void setMerchId(Integer merchId) { this.merchId = merchId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public java.math.BigDecimal getPrice() { return price; }
    public void setPrice(java.math.BigDecimal price) { this.price = price; }
    public Integer getQuantityInStock() { return quantityInStock; }
    public void setQuantityInStock(Integer quantityInStock) { this.quantityInStock = quantityInStock; }

    @Override
    public String toString() {
        return "Merch{id=" + merchId + ", name='" + name + "', type='" + type + "', price=" + price + ", qty=" + quantityInStock + "}";
    }
}
