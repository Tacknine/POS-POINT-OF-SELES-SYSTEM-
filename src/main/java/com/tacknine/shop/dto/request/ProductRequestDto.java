package com.tacknine.shop.dto.request;

import java.math.BigDecimal;

public class ProductRequestDto {
    private String name;
    private String description;
    private int stock;
    private BigDecimal price;
    private String category;

    public ProductRequestDto() {
    }

    public ProductRequestDto(String name, String description, int stock, BigDecimal price, String category) {
        this.name = name;
        this.description = description;
        this.stock = stock;
        this.price = price;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}