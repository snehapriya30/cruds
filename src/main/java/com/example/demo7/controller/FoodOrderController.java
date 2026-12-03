package com.example.demo7.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import com.example.demo7.entity.FoodOrder;
import com.example.demo7.service.FoodOrderService;

@RestController
@RequestMapping("/api/orders")
public class FoodOrderController {

    private final FoodOrderService orderService;

    public FoodOrderController(FoodOrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public FoodOrder placeOrder(@RequestBody FoodOrder order) {
        return orderService.placeOrder(order);
    }

    @GetMapping
    public List<FoodOrder> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public FoodOrder getOrderById(@PathVariable Integer id) {
        return orderService.getOrderById(id);
    }

    @PutMapping("/{id}")
    public FoodOrder updateOrder(
            @PathVariable Integer id,
            @RequestBody FoodOrder order) {
        return orderService.updateOrder(id, order);
    }

    @DeleteMapping("/{id}")
    public String deleteOrder(@PathVariable Integer id) {
        return orderService.deleteOrder(id);
    }

    @GetMapping("/customer/{name}")
    public List<FoodOrder> getOrdersByCustomer(
            @PathVariable String name) {
        return orderService.getOrdersByCustomer(name);
    }

    @GetMapping("/status/{status}")
    public List<FoodOrder> getOrdersByStatus(
            @PathVariable String status) {
        return orderService.getOrdersByStatus(status);
    }

    @GetMapping("/date/{date}")
    public List<FoodOrder> getOrdersByDate(
            @PathVariable
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date) {
        return orderService.getOrdersByDate(date);
    }
}