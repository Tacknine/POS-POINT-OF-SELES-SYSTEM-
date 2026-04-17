package com.tacknine.shop.mapper;

import com.tacknine.shop.dto.response.ProductResponseDto;
import com.tacknine.shop.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductResponseDto toDto(Product product) {

        if (product == null) {
            return null;
        }

        return new ProductResponseDto(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getStock(),
                product.getPrice(),
                product.getCategory()
        );
    }}