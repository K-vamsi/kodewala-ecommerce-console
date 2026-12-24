package com.kodewala.ecommerce.service;

import com.kodewala.ecommerce.exception.*;
import com.kodewala.ecommerce.model.*;
import com.kodewala.ecommerce.repository.OrderRepository;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class OrderService {
    private final OrderRepository orderRepo;
    private final CartService cartService;
    private final ProductService productService;

    public OrderService(OrderRepository orderRepo, CartService cartService, ProductService productService) {
        this.orderRepo = orderRepo;
        this.cartService = cartService;
        this.productService = productService;
    }

    public Order placeOrder(int customerId) {
        List<CartItem> cart = cartService.viewCart(customerId);
        if (cart.isEmpty()) throw new InvalidOrderException("Cannot place an order with an empty cart.");

        for (CartItem item : cart) {
            Product p = productService.getById(item.getProductId());
            if (item.getQuantity() > p.getStockQuantity()) {
                throw new InsufficientStockException("Insufficient stock for " + p.getName());
            }
        }
        for (CartItem item : cart) {
            Product p = productService.getById(item.getProductId());
            p.setStockQuantity(p.getStockQuantity() - item.getQuantity());
        }

        double total = cartService.calculateTotal(customerId);
        String orderId = "ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Order order = new Order(orderId, customerId, cart, total, OrderStatus.PLACED, LocalDate.now());
        orderRepo.save(order);
        cartService.clearCart(customerId);
        return order;
    }

    public List<Order> getOrdersByCustomer(int customerId) {
        return orderRepo.findAll().stream().filter(o -> o.getCustomerId() == customerId).collect(Collectors.toList());
    }

    public List<Order> getAllOrders() { return orderRepo.findAll(); }

    public void cancelOrder(String orderId, int customerId) {
        Order order = orderRepo.findById(orderId)
                .orElseThrow(() -> new InvalidOrderException("Order " + orderId + " not found."));
        if (order.getCustomerId() != customerId) {
            throw new InvalidOrderException("Order does not belong to customer #" + customerId);
        }
        if (order.getOrderStatus() == OrderStatus.CANCELLED || order.getOrderStatus() == OrderStatus.DELIVERED) {
            throw new InvalidOrderException("Order in status " + order.getOrderStatus() + " cannot be cancelled.");
        }
        for (CartItem item : order.getItems()) {
            Product p = productService.getById(item.getProductId());
            p.setStockQuantity(p.getStockQuantity() + item.getQuantity());
        }
        order.setOrderStatus(OrderStatus.CANCELLED);
    }
}
