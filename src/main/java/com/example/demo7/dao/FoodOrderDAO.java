package com.example.demo7.dao;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.example.demo7.entity.FoodOrder;

public interface FoodOrderDAO {

    FoodOrder save(FoodOrder order);

    List<FoodOrder> findAll();

    Optional<FoodOrder> findById(Integer id);

    FoodOrder update(FoodOrder order);

    void delete(Integer id);

    List<FoodOrder> findByCustomer(String customerName);

    List<FoodOrder> findByStatus(String orderStatus);

    List<FoodOrder> findByDate(LocalDate orderDate);
}