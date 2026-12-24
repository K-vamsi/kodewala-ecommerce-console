package com.kodewala.ecommerce.repository;

import com.kodewala.ecommerce.model.CartItem;
import java.util.*;

public class CartRepository {
    private final Map<Integer, List<CartItem>> carts = new HashMap<>();

    public List<CartItem> getOrCreateCart(int customerId) {
        return carts.computeIfAbsent(customerId, k -> new ArrayList<>());
    }

    public void clearCart(int customerId) { carts.remove(customerId); }
}
