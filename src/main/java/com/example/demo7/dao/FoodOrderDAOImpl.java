package com.example.demo7.dao;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.demo7.entity.FoodOrder;
import com.example.demo7.repository.FoodOrderRepository;

@Repository
public class FoodOrderDAOImpl implements FoodOrderDAO {

    private final FoodOrderRepository repository;

    public FoodOrderDAOImpl(FoodOrderRepository repository) {
        this.repository = repository;
    }

    @Override
    public FoodOrder save(FoodOrder order) {
        return repository.save(order);
    }

    @Override
    public List<FoodOrder> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<FoodOrder> findById(Integer id) {
        return repository.findById(id);
    }

    @Override
    public FoodOrder update(FoodOrder order) {
        return repository.save(order);
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }

    @Override
    public List<FoodOrder> findByCustomer(String customerName) {
        return repository.findByCustomerName(customerName);
    }

    @Override
    public List<FoodOrder> findByStatus(String orderStatus) {
        return repository.findByOrderStatus(orderStatus);
    }

    @Override
    public List<FoodOrder> findByDate(LocalDate orderDate) {
        return repository.findByOrderDate(orderDate);
    }
}