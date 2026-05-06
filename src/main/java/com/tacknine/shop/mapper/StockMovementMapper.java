package com.tacknine.shop.mapper;

import com.tacknine.shop.dto.request.StockMovementRequestDto;
import com.tacknine.shop.dto.response.StockMovementResponseDto;
import com.tacknine.shop.entity.Product;
import com.tacknine.shop.entity.StockMovement;

public class StockMovementMapper {

    public static StockMovement toEntity(StockMovementRequestDto dto) {

        StockMovement sm = new StockMovement();
        sm.setProductId(dto.getProductId());
        sm.setType(dto.getType());
        sm.setQuantity(dto.getQuantity());
        sm.setReason(dto.getReason());
        return sm;
    }

    public static StockMovementResponseDto toDto(StockMovement sm, Product product) {

        StockMovementResponseDto dto = new StockMovementResponseDto();

        dto.setId(sm.getId());
        dto.setProductId(sm.getProductId());
        dto.setProductName(product.getName());
        dto.setType(sm.getType());
        dto.setQuantity(sm.getQuantity());
        dto.setReason(sm.getReason());
        dto.setCreatedAt(sm.getCreatedAt());

        return dto;
    }
}
