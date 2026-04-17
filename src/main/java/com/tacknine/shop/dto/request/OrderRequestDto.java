package com.tacknine.shop.dto.request;

import java.util.List;

public class OrderRequestDto {

    private Long customerId;

    private List<OrderItemRequestDto> items;

    public OrderRequestDto() {
    }
    public OrderRequestDto(Long customerId) {
        this.customerId = customerId;
    }
    public Long getCustomerId() {
        return customerId;
    }
    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }
    public List<OrderItemRequestDto> getItems() {
        return items;
    }
    public void setItems(List<OrderItemRequestDto> items) {
        this.items = items;
    }
}
