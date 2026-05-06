package com.tacknine.shop.service.imp;

import com.tacknine.shop.dto.request.StockMovementRequestDto;
import com.tacknine.shop.dto.response.StockMovementResponseDto;
import com.tacknine.shop.entity.Product;
import com.tacknine.shop.entity.StockMovement;
import com.tacknine.shop.mapper.StockMovementMapper;
import com.tacknine.shop.repository.ProductRepository;
import com.tacknine.shop.repository.StockMovementRepository;
import com.tacknine.shop.service.StockMovementService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
@Service
public class StockMovementServiceImpl implements StockMovementService {

    @Autowired
    private StockMovementRepository stockMovementRepository;

    @Autowired
    private ProductRepository productRepository;

    @Override
    @Transactional
    public StockMovementResponseDto create(StockMovementRequestDto dto) {

        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        StockMovement sm = StockMovementMapper.toEntity(dto);
        sm.setCreatedAt(LocalDateTime.now());

        // STOCK UPDATE LOGIC
        if ("IN".equalsIgnoreCase(dto.getType())) {

            product.setStock(product.getStock() + dto.getQuantity());

        } else if ("OUT".equalsIgnoreCase(dto.getType())) {

            if (product.getStock() < dto.getQuantity()) {
                throw new RuntimeException("Insufficient stock");
            }

            product.setStock(product.getStock() - dto.getQuantity());
        } else {
            throw new RuntimeException("Invalid movement type");
        }

        productRepository.save(product);

        StockMovement saved = stockMovementRepository.save(sm);

        return (StockMovementResponseDto) StockMovementMapper.toDto(saved, product);
    }
    @Override
    public List<StockMovementResponseDto> getAll() {

        List<StockMovement> movements = stockMovementRepository.findAll();

        Map<Long, Product> productMap = productRepository.findAll()
                .stream()
                .collect(Collectors.toMap(Product::getId, p -> p));

        return movements.stream()
                .map(sm -> {

                    Product product = productMap.get(sm.getProductId());

                    if (product == null) {
                        throw new RuntimeException("Product not found for movement id: " + sm.getId());
                    }

                    return new StockMovementResponseDto(
                            sm.getId(),
                            sm.getProductId(),
                            product.getName(),
                            sm.getType(),
                            sm.getQuantity(),
                            sm.getReason(),
                            sm.getCreatedAt()
                    );
                })
                .collect(Collectors.toList());
    }
}