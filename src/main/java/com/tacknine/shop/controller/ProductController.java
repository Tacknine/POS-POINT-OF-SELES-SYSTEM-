package com.tacknine.shop.controller;

import com.tacknine.shop.dto.request.ProductRequestDto;
import com.tacknine.shop.dto.response.ApiResponse;
import com.tacknine.shop.dto.response.ProductResponseDto;
import com.tacknine.shop.service.ProductService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // ✅ CREATE
    @PostMapping
    public ApiResponse<ProductResponseDto> create(
            @RequestBody ProductRequestDto request,
            HttpServletRequest httpRequest) {

        return new ApiResponse<>(
                true,
                201,
                "Product created successfully",
                httpRequest.getRequestURI(),
                service.create(request)
        );
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public ApiResponse<ProductResponseDto> getById(
            @PathVariable Long id,
            HttpServletRequest httpRequest) {

        return new ApiResponse<>(
                true,
                200,
                "Product fetched successfully",
                httpRequest.getRequestURI(),
                service.getById(id)
        );
    }

    // ✅ GET ALL
    @GetMapping
    public ApiResponse<List<ProductResponseDto>> getAll(
            HttpServletRequest httpRequest) {

        return new ApiResponse<>(
                true,
                200,
                "Products fetched successfully",
                httpRequest.getRequestURI(),
                service.getAll()
        );
    }

    // ✅ UPDATE
    @PutMapping("/{id}")
    public ApiResponse<ProductResponseDto> update(
            @PathVariable Long id,
            @RequestBody ProductRequestDto request,
            HttpServletRequest httpRequest) {

        return new ApiResponse<>(
                true,
                200,
                "Product updated successfully",
                httpRequest.getRequestURI(),
                service.update(id, request)
        );
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(
            @PathVariable Long id,
            HttpServletRequest httpRequest) {

        service.delete(id);

        return new ApiResponse<>(
                true,
                200,
                "Product deleted successfully",
                httpRequest.getRequestURI(),
                "DELETED"
        );
    }

    // ✅ ADD STOCK
    @PatchMapping("/{id}/add-stock")
    public ApiResponse<String> addStock(
            @PathVariable Long id,
            @RequestParam int quantity,
            HttpServletRequest httpRequest) {

        service.addStock(id, quantity);

        return new ApiResponse<>(
                true,
                200,
                "Stock added successfully",
                httpRequest.getRequestURI(),
                "UPDATED"
        );
    }

    // ✅ REDUCE STOCK
    @PatchMapping("/{id}/reduce-stock")
    public ApiResponse<String> reduceStock(
            @PathVariable Long id,
            @RequestParam int quantity,
            HttpServletRequest httpRequest) {

        service.reduceStock(id, quantity);

        return new ApiResponse<>(
                true,
                200,
                "Stock reduced successfully",
                httpRequest.getRequestURI(),
                "UPDATED"
        );
    }
}