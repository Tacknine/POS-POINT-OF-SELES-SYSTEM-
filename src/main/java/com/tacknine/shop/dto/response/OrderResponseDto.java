package com.tacknine.shop.dto.response;

import java.math.BigDecimal;
import java.util.List;

public class OrderResponseDto {

    private Long orderId;
    private Long customerId;
    private String customerName;
    private List<OrderItemResponseDto> items;
    private BigDecimal total;
    private String status;


    public OrderResponseDto() {
    }

    public OrderResponseDto(Long orderId, Long customerId, String customerName, List<OrderItemResponseDto> items, BigDecimal total, String status) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.customerName = customerName;
        this.items = items;
        this.total = total;
        this.status = status;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public List<OrderItemResponseDto> getItems() {
        return items;
    }

    public void setItems(List<OrderItemResponseDto> items) {
        this.items = items;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }
}
