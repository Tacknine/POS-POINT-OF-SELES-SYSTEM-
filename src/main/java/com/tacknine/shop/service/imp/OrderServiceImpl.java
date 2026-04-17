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
import com.tacknine.shop.service.OrderService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepo;
    private final CustomerRepository customerRepo;
    private final ProductRepository productRepo;
    private final OrderMapper mapper;

    public OrderServiceImpl(OrderRepository orderRepo,
                            CustomerRepository customerRepo,
                            ProductRepository productRepo,
                            OrderMapper mapper) {
        this.orderRepo = orderRepo;
        this.customerRepo = customerRepo;
        this.productRepo = productRepo;
        this.mapper = mapper;
    }

    // ================= CREATE ORDER =================
    @Override
    @Transactional
    public OrderResponseDto createOrder(OrderRequestDto request) {

        // 1. VALIDATE ITEMS
        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new BadRequestException("Order must have at least one item");
        }

        // 2. FIND CUSTOMER
        Customer customer = customerRepo.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        // 3. CREATE ORDER
        Order order = new Order();
        order.setCustomer(customer);
        order.setStatus("PENDING");

        List<OrderItem> items = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        // 4. PROCESS ITEMS
        for (OrderItemRequestDto itemReq : request.getItems()) {

            if (itemReq.getQuantity() <= 0) {
                throw new BadRequestException("Quantity must be greater than 0");
            }

            Product product = productRepo.findById(itemReq.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

            int qty = itemReq.getQuantity();

            // VALIDATE STOCK
            if (product.getStock() < qty) {
                throw new BadRequestException("Not enough stock for: " + product.getName());
            }

            // DEDUCT STOCK (no need to call save due to @Transactional)
            product.setStock(product.getStock() - qty);

            // CREATE ORDER ITEM
            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(qty);
            item.setPrice(product.getPrice());

            items.add(item);

            // CALCULATE TOTAL
            BigDecimal subtotal =
                    product.getPrice().multiply(BigDecimal.valueOf(qty));

            total = total.add(subtotal);
        }

        // 5. SET ORDER ITEMS + TOTAL
        order.setItems(items);
        order.setTotal(total);

        // 6. SAVE ORDER (cascade should save items)
        Order saved = orderRepo.save(order);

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