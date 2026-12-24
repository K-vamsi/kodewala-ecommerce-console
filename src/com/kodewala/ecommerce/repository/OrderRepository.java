package com.kodewala.ecommerce.repository;

import com.kodewala.ecommerce.model.Order;
import java.util.*;

public class OrderRepository {
    private final List<Order> orders = new ArrayList<>();

    public void save(Order order) { orders.add(order); }

    public Optional<Order> findById(String orderId) {
        return orders.stream().filter(o -> o.getOrderId().equalsIgnoreCase(orderId)).findFirst();
    }

    public List<Order> findAll() { return orders; }
}
