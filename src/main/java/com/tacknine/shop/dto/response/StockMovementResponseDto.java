package com.tacknine.shop.dto.response;

import java.time.LocalDateTime;

public class StockMovementResponseDto {
    private Long id;
    private Long productId;
    private String productName;
    private String type;
    private Integer quantity;
    private String reason;
    private LocalDateTime createdAt;


    public StockMovementResponseDto() {}
    public StockMovementResponseDto(Long id,
                                    Long productId,
                                    String productName,
                                    String type,
                                    Integer quantity,
                                    String reason) {
        this.id = id;
        this.productId = productId;
        this.productName = productName;
        this.type = type;
        this.quantity = quantity;
        this.reason = reason;

    }

    public StockMovementResponseDto(Long id, Long productId, String name, String type, int quantity, String reason, LocalDateTime createdAt) {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
