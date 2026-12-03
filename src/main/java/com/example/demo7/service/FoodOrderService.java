package com.example.demo7.service;


import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo7.dao.FoodOrderDAO;
import com.example.demo7.entity.FoodOrder;

@Service
public class FoodOrderService {

    private final FoodOrderDAO orderDAO;

    private static final Set<String> VALID_STATUSES = Set.of(
        "PENDING", "PREPARING", "DELIVERED", "CANCELLED"
    );

    public FoodOrderService(FoodOrderDAO orderDAO) {
        this.orderDAO = orderDAO;
    }

    private void validateOrder(FoodOrder order) {

        if (order.getCustomerName() == null ||
            order.getCustomerName().isBlank()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Customer name is required");
        }

        if (order.getPhoneNumber() == null ||
            order.getPhoneNumber().isBlank() ||
            order.getPhoneNumber().length() > 15) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Valid phone number is required");
        }

        if (order.getFoodName() == null ||
            order.getFoodName().isBlank()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Food name is required");
        }

        if (order.getQuantity() == null || order.getQuantity() <= 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Quantity must be greater than zero");
        }

        if (order.getPrice() == null || order.getPrice() <= 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Price must be greater than zero");
        }

        if (order.getOrderStatus() == null) {
            order.setOrderStatus("PENDING");
        } else {
            order.setOrderStatus(order.getOrderStatus().toUpperCase());

            if (!VALID_STATUSES.contains(order.getOrderStatus())) {
                throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Status must be PENDING, PREPARING, DELIVERED or CANCELLED");
            }
        }

        if (order.getOrderDate() == null) {
            order.setOrderDate(LocalDate.now());
        }
    }

    public FoodOrder placeOrder(FoodOrder order) {

        validateOrder(order);

        double total = order.getQuantity() * order.getPrice();
        order.setTotalAmount(total);

        return orderDAO.save(order);
    }

    public List<FoodOrder> getAllOrders() {
        return orderDAO.findAll();
    }

    public FoodOrder getOrderById(Integer id) {

        return orderDAO.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Order not found with ID: " + id));
    }

    public FoodOrder updateOrder(Integer id, FoodOrder newOrder) {

        FoodOrder existingOrder = getOrderById(id);

        newOrder.setId(id);

        validateOrder(newOrder);

        double total = newOrder.getQuantity() * newOrder.getPrice();
        newOrder.setTotalAmount(total);

        return orderDAO.update(newOrder);
    }

    public String deleteOrder(Integer id) {

        getOrderById(id);

        orderDAO.delete(id);

        return "Order deleted successfully";
    }

    public List<FoodOrder> getOrdersByCustomer(String customerName) {
        return orderDAO.findByCustomer(customerName);
    }

    public List<FoodOrder> getOrdersByStatus(String status) {

        String normalizedStatus = status.toUpperCase();

        if (!VALID_STATUSES.contains(normalizedStatus)) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Invalid order status");
        }

        return orderDAO.findByStatus(normalizedStatus);
    }

    public List<FoodOrder> getOrdersByDate(LocalDate date) {
        return orderDAO.findByDate(date);
    }
}