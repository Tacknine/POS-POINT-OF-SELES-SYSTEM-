package com.tacknine.shop.service.impl;

import com.tacknine.shop.dto.request.ProductRequestDto;
import com.tacknine.shop.dto.response.ProductResponseDto;
import com.tacknine.shop.entity.Product;
import com.tacknine.shop.exception.BadRequestException;
import com.tacknine.shop.exception.ResourceNotFoundException;
import com.tacknine.shop.mapper.ProductMapper;
import com.tacknine.shop.repository.ProductRepository;
import com.tacknine.shop.service.ProductService;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;
    private final ProductMapper mapper;

    public ProductServiceImpl(ProductRepository repo, ProductMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    @Override
    public ProductResponseDto create(ProductRequestDto request) {

        Product p = new Product();
        p.setName(request.getName());
        p.setDescription(request.getDescription());
        p.setPrice(request.getPrice());
        p.setStock(request.getStock());
        p.setCategory(request.getCategory());

        return mapper.toDto(repo.save(p));
    }

    @Override
    public List<ProductResponseDto> getAll() {
        return repo.findAll()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProductResponseDto getById(Long id) {
        Product p = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        return mapper.toDto(p);
    }

    @Override
    public ProductResponseDto update(Long id, ProductRequestDto request) {

        Product p = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        p.setName(request.getName());
        p.setDescription(request.getDescription());
        p.setPrice(request.getPrice());
        p.setStock(request.getStock());
        p.setCategory(request.getCategory());

        return mapper.toDto(repo.save(p));
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Product not found");
        }
        repo.deleteById(id);
    }

    @Override
    public void addStock(Long productId, int quantity) {

        if (quantity <= 0) {
            throw new BadRequestException("Quantity must be greater than 0");
        }

        Product p = repo.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        p.setStock(p.getStock() + quantity);

        repo.save(p);
    }

    @Override
    public void reduceStock(Long productId, int quantity) {

        if (quantity <= 0) {
            throw new BadRequestException("Quantity must be greater than 0");
        }

        Product p = repo.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        if (p.getStock() < quantity) {
            throw new BadRequestException("Not enough stock available");
        }

        p.setStock(p.getStock() - quantity);

        repo.save(p);
    }
}