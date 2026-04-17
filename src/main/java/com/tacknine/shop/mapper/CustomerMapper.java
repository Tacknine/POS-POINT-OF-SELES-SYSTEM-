package com.tacknine.shop.mapper;

import com.tacknine.shop.dto.response.CustomerResponseDto;
import com.tacknine.shop.entity.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

    public CustomerResponseDto toDto(Customer customer) {

        int totalOrders = 0;

        if (customer.getOrders() != null) {
            totalOrders = customer.getOrders().size();
        }

        return new CustomerResponseDto(
                customer.getId(),
                customer.getName(),
                customer.getEmail(),
                customer.getPhone(),
                totalOrders
        );
    }
}