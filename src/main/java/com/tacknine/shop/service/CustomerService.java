package com.tacknine.shop.service;

import com.tacknine.shop.dto.request.CustomerRequestDto;
import com.tacknine.shop.dto.response.CustomerResponseDto;

import java.util.List;

public interface CustomerService {

    CustomerResponseDto create(CustomerRequestDto request);

    List<CustomerResponseDto> getAll();

    CustomerResponseDto getById(Long id);

    CustomerResponseDto update(Long id, CustomerRequestDto request);

    void delete(Long id);
}