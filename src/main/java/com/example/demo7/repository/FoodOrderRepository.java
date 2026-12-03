package com.example.demo7.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo7.entity.FoodOrder;

public interface FoodOrderRepository
        extends JpaRepository<FoodOrder, Integer> {

    List<FoodOrder> findByCustomerName(String customerName);

    List<FoodOrder> findByOrderStatus(String orderStatus);

    List<FoodOrder> findByOrderDate(LocalDate orderDate);
}