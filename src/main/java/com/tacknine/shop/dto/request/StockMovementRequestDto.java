package com.tacknine.shop.dto.request;

public class StockMovementRequestDto {
    private Long productId;
    private String type; // IN / OUT
    private Integer quantity;
    private String reason;


    public StockMovementRequestDto() {}
    public StockMovementRequestDto(Long productId, String type, Integer quantity, String reason) {
        this.productId = productId;
        this.type = type;
        this.quantity = quantity;
        this.reason = reason;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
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
}
