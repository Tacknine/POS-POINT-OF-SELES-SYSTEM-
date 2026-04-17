package com.tacknine.shop.repository;

import com.tacknine.shop.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long>{
List<Customer> findByName(String name);
}
