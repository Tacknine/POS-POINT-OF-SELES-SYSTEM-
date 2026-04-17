package com.tacknine.shop.dto.response;

import java.math.BigDecimal;

public class ProductResponseDto {
    private Long id;
    private String name;
    private String description;
    private int stock;
    private BigDecimal price;
    private String category;

    public ProductResponseDto() {
    }
    public ProductResponseDto(Long id, String name, String description, int stock, BigDecimal price, String category) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.stock = stock;
        this.price = price;
        this.category = category;

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
