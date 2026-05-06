package com.tacknine.shop.service.imp;

import com.tacknine.shop.dto.request.OrderItemRequestDto;
import com.tacknine.shop.dto.request.OrderRequestDto;
import com.tacknine.shop.dto.response.OrderResponseDto;
import com.tacknine.shop.entity.Customer;
import com.tacknine.shop.entity.Order;
import com.tacknine.shop.entity.OrderItem;
import com.tacknine.shop.entity.Product;
import com.tacknine.shop.exception.ResourceNotFoundException;
import com.tacknine.shop.exception.BadRequestException;
import com.tacknine.shop.mapper.OrderMapper;
import com.tacknine.shop.repository.CustomerRepository;
import com.tacknine.shop.repository.OrderRepository;
import com.tacknine.shop.repository.ProductRepository;
import com.tacknine.shop.repository.StockMovementRepository;
import com.tacknine.shop.service.OrderService;
import com.tacknine.shop.entity.StockMovement;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepo;
    private final CustomerRepository customerRepo;
    private final ProductRepository productRepo;
    private final OrderMapper mapper;
    private final StockMovementRepository stockMovementRepo;

    public OrderServiceImpl(
            OrderRepository orderRepo,
            CustomerRepository customerRepo,
            ProductRepository productRepo,
            OrderMapper mapper,
            StockMovementRepository stockMovementRepo) {

        this.orderRepo = orderRepo;
        this.customerRepo = customerRepo;
        this.productRepo = productRepo;
        this.mapper = mapper;
        this.stockMovementRepo = stockMovementRepo;
    }

    // ================= CREATE ORDER =================
    @Override
    @Transactional
    public OrderResponseDto createOrder(OrderRequestDto request) {

        // 1. Validate items
        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new BadRequestException("Order must have at least one item");
        }

        // 2. Find customer
        Customer customer = customerRepo.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        // 3. Load products once
        List<Long> productIds = request.getItems()
                .stream()
                .map(OrderItemRequestDto::getProductId)
                .toList();

        List<Product> products = productRepo.findAllById(productIds);

        Map<Long, Product> productMap = products.stream()
                .collect(Collectors.toMap(Product::getId, p -> p));

        // 4. Create order
        Order order = new Order();
        order.setCustomer(customer);
        order.setStatus("PENDING");

        List<OrderItem> items = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        // 5. Process items (NO STOCK MOVEMENT HERE 🚫)
        for (OrderItemRequestDto itemReq : request.getItems()) {

            Product product = productMap.get(itemReq.getProductId());

            if (product == null) {
                throw new ResourceNotFoundException("Product not found");
            }

            int qty = itemReq.getQuantity();

            if (qty <= 0) {
                throw new BadRequestException("Quantity must be greater than 0");
            }

            if (product.getStock() < qty) {
                throw new BadRequestException("Not enough stock for: " + product.getName());
            }

            // Deduct stock
            product.setStock(product.getStock() - qty);

            // Order item
            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(qty);
            item.setPrice(product.getPrice());

            items.add(item);

            // Total
            BigDecimal subtotal =
                    product.getPrice().multiply(BigDecimal.valueOf(qty));

            total = total.add(subtotal);
        }

        // 6. Save order
        order.setItems(items);
        order.setTotal(total);

        Order saved = orderRepo.save(order);

        // 🔥 7. STOCK MOVEMENT (ONLY HERE ✅)
        for (OrderItem item : saved.getItems()) {

            StockMovement sm = new StockMovement();
            sm.setProductId(item.getProduct().getId());
            sm.setType("OUT");
            sm.setQuantity(item.getQuantity());
            sm.setReason("Order #" + saved.getId());

            stockMovementRepo.save(sm);
        }

        // 8. RETURN DTO
        return mapper.toDto(saved);
    }

    // ================= GET ALL =================
    @Override
    public List<OrderResponseDto> getAll() {
        return orderRepo.findAll()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    // ================= GET BY ID =================
    @Override
    public OrderResponseDto getById(Long id) {

        Order order = orderRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));

        return mapper.toDto(order);
    }

    // ================= DELETE =================
    @Override
    public void delete(Long id) {

        if (!orderRepo.existsById(id)) {
            throw new ResourceNotFoundException("Order not found");
        }

        orderRepo.deleteById(id);
    }
}