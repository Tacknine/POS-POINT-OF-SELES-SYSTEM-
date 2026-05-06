package com.tacknine.shop.controller;

import com.tacknine.shop.dto.request.CustomerRequestDto;
import com.tacknine.shop.dto.response.ApiResponse;
import com.tacknine.shop.dto.response.CustomerResponseDto;
import com.tacknine.shop.service.CustomerService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    // ================= CREATE CUSTOMER =================
    @PostMapping
    public ApiResponse<CustomerResponseDto> create(
            @RequestBody CustomerRequestDto request,
            HttpServletRequest httpRequest) {

        CustomerResponseDto response = service.create(request);

        return new ApiResponse<>(
                true,
                201,
                "Customer created successfully",
                httpRequest.getRequestURI(),
                response
        );
    }

    // ================= GET ALL =================
    @GetMapping
    public ApiResponse<List<CustomerResponseDto>> getAll(
            @PageableDefault(sort = "id", direction = Sort.Direction.DESC)
            Pageable pageable,
            HttpServletRequest request) {

        List<CustomerResponseDto> response = service.getAll();

        return new ApiResponse<>(
                true,
                200,
                "Customers fetched successfully",
                request.getRequestURI(),
                response
        );
    }



    // ================= GET BY ID =================
    @GetMapping("/{id}")
    public ApiResponse<CustomerResponseDto> getById(
            @PathVariable Long id,
            HttpServletRequest httpRequest) {

        CustomerResponseDto response = service.getById(id);

        return new ApiResponse<>(
                true,
                200,
                "Customer fetched successfully",
                httpRequest.getRequestURI(),
                response
        );
    }

    // ================= UPDATE =================
    @PutMapping("/{id}")
    public ApiResponse<CustomerResponseDto> update(
            @PathVariable Long id,
            @RequestBody CustomerRequestDto request,
            HttpServletRequest httpRequest) {

        CustomerResponseDto response = service.update(id, request);

        return new ApiResponse<>(
                true,
                200,
                "Customer updated successfully",
                httpRequest.getRequestURI(),
                response
        );
    }

    // ================= DELETE =================
    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(
            @PathVariable Long id,
            HttpServletRequest httpRequest) {

        service.delete(id);

        return new ApiResponse<>(
                true,
                200,
                "Customer deleted successfully",
                httpRequest.getRequestURI(),
                "DELETED"
        );
    }
}