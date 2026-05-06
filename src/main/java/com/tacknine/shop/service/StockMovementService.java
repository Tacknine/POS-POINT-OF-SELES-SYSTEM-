package com.tacknine.shop.service;

import com.tacknine.shop.dto.request.StockMovementRequestDto;
import com.tacknine.shop.dto.response.StockMovementResponseDto;

import java.util.List;

public interface StockMovementService {
    StockMovementResponseDto create(StockMovementRequestDto dto);

    List<StockMovementResponseDto> getAll();

}
