package com.tacknine.shop.service.imp;

import com.tacknine.shop.dto.request.CustomerRequestDto;
import com.tacknine.shop.dto.response.CustomerResponseDto;
import com.tacknine.shop.entity.Customer;
import com.tacknine.shop.exception.ResourceNotFoundException;
import com.tacknine.shop.mapper.CustomerMapper;
import com.tacknine.shop.repository.CustomerRepository;
import com.tacknine.shop.service.CustomerService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repo;
    private final CustomerMapper mapper;

    public CustomerServiceImpl(CustomerRepository repo, CustomerMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    @Override
    public CustomerResponseDto create(CustomerRequestDto request) {

        Customer customer = new Customer();
        customer.setName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());

        return mapper.toDto(repo.save(customer));
    }

    @Override
    public List<CustomerResponseDto> getAll() {
        return repo.findAll()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public CustomerResponseDto getById(Long id) {
        Customer customer = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        return mapper.toDto(customer);
    }

    @Override
    public CustomerResponseDto update(Long id, CustomerRequestDto request) {

        Customer customer = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        customer.setName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());

        return  mapper.toDto(repo.save(customer));
    }

    @Override
    public void delete(Long id) {
        Customer customer = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + id));

        repo.delete(customer);
    }
}