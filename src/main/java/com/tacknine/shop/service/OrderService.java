package com.tacknine.shop.service;

import com.tacknine.shop.dto.request.OrderRequestDto;
import com.tacknine.shop.dto.response.OrderResponseDto;

import java.util.List;

public interface OrderService {

    // CREATE ORDER
    OrderResponseDto createOrder(OrderRequestDto request);

    // GET ALL ORDERS
    List<OrderResponseDto> getAll();

    // GET ORDER BY ID
    OrderResponseDto getById(Long id);

    // DELETE ORDER
    void delete(Long id);
}