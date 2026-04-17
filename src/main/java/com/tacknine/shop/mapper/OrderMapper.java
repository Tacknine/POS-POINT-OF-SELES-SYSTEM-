package com.tacknine.shop.mapper;

import com.tacknine.shop.dto.response.OrderItemResponseDto;
import com.tacknine.shop.dto.response.OrderResponseDto;
import com.tacknine.shop.entity.Order;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrderMapper {

    private final OrderItemMapper orderItemMapper;

    public OrderMapper(OrderItemMapper orderItemMapper) {
        this.orderItemMapper = orderItemMapper;
    }

    public OrderResponseDto toDto(Order order) {

        List<OrderItemResponseDto> items =
                order.getItems() == null
                        ? List.of()
                        : order.getItems()
                        .stream()
                        .map(orderItemMapper::toDto)
                        .collect(Collectors.toList());

        return new OrderResponseDto(
                order.getId(),
                order.getCustomer().getId(),
                order.getCustomer().getName(),
                items,
                order.getTotal(),
                order.getStatus()
        );
    }
}