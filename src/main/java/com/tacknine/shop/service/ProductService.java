package com.tacknine.shop.service;

import com.tacknine.shop.dto.request.ProductRequestDto;
import com.tacknine.shop.dto.response.ProductResponseDto;

import java.util.List;

public interface ProductService {

    // CREATE PRODUCT
    ProductResponseDto create(ProductRequestDto request);

    // GET ALL PRODUCTS
    List<ProductResponseDto> getAll();

    // GET PRODUCT BY ID
    ProductResponseDto getById(Long id);

    // UPDATE PRODUCT
    ProductResponseDto update(Long id, ProductRequestDto request);

    // DELETE PRODUCT
    void delete(Long id);

    // ADD STOCK
    void addStock(Long productId, int quantity);

    // REDUCE STOCK (optional but powerful 🔥)
    void reduceStock(Long productId, int quantity);
}