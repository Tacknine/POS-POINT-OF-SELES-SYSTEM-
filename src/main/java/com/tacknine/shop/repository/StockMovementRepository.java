package com.tacknine.shop.repository;

import com.tacknine.shop.dto.response.StockMovementResponseDto;
import com.tacknine.shop.entity.StockMovement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StockMovementRepository extends JpaRepository<StockMovement, Long> {

}