package com.kodewala.ecommerce.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {
    private String orderId;
    private int customerId;
    private List<CartItem> items;
    private double totalAmount;
    private OrderStatus orderStatus;
    private LocalDate orderDate;

    public Order(String orderId, int customerId, List<CartItem> items, double totalAmount,
                 OrderStatus orderStatus, LocalDate orderDate) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.items = new ArrayList<>();
        for (CartItem item : items) {
            this.items.add(new CartItem(item));
        }
        this.totalAmount = totalAmount;
        this.orderStatus = orderStatus;
        this.orderDate = orderDate;
    }

    public String getOrderId() { return orderId; }
    public int getCustomerId() { return customerId; }
    public List<CartItem> getItems() { return Collections.unmodifiableList(items); }
    public double getTotalAmount() { return totalAmount; }
    public OrderStatus getOrderStatus() { return orderStatus; }
    public void setOrderStatus(OrderStatus orderStatus) { this.orderStatus = orderStatus; }
    public LocalDate getOrderDate() { return orderDate; }

    @Override
    public String toString() {
        return String.format("Order %s | Customer #%d | %s | %s | Rs. %.2f | Items: %d",
                orderId, customerId, orderDate, orderStatus, totalAmount, items.size());
    }
}
