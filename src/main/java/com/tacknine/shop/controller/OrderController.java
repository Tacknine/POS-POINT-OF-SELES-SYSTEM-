package com.tacknine.shop.controller;

import com.tacknine.shop.dto.request.OrderRequestDto;
import com.tacknine.shop.dto.response.ApiResponse;
import com.tacknine.shop.dto.response.OrderResponseDto;
import com.tacknine.shop.service.OrderService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    // CREATE ORDER
    @PostMapping
    public ApiResponse<OrderResponseDto> createOrder(
            @RequestBody OrderRequestDto request,
            HttpServletRequest httpRequest) {

        return new ApiResponse<>(
                true,
                201,
                "Order created successfully",
                httpRequest.getRequestURI(),
                service.createOrder(request)
        );
    }

    // GET ORDER BY ID
    @GetMapping("/{id}")
    public ApiResponse<OrderResponseDto> getById(
            @PathVariable Long id,
            HttpServletRequest httpRequest) {

        return new ApiResponse<>(
                true,
                200,
                "Order fetched successfully",
                httpRequest.getRequestURI(),
                service.getById(id)
        );
    }

    // GET ALL ORDERS
    @GetMapping
    public ApiResponse<List<OrderResponseDto>> getAll(
            HttpServletRequest httpRequest) {

        return new ApiResponse<>(
                true,
                200,
                "Orders fetched successfully",
                httpRequest.getRequestURI(),
                service.getAll()
        );
    }

    // DELETE ORDER
    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(
            @PathVariable Long id,
            HttpServletRequest httpRequest) {

        service.delete(id);

        return new ApiResponse<>(
                true,
                200,
                "Order deleted successfully",
                httpRequest.getRequestURI(),
                "DELETED"
        );
    }
}