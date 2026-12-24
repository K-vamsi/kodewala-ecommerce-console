package com.kodewala.ecommerce.model;

public class CartItem {
    private int productId;
    private String productName;
    private double price;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.productId = product.getProductId();
        this.productName = product.getName();
        this.price = product.getPrice();
        this.quantity = quantity;
    }

    public CartItem(CartItem other) {
        this.productId = other.productId;
        this.productName = other.productName;
        this.price = other.price;
        this.quantity = other.quantity;
    }

    public int getProductId() { return productId; }
    public String getProductName() { return productName; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getTotalPrice() { return price * quantity; }

    @Override
    public String toString() {
        return String.format("%s (ID: %d) x %d @ Rs. %.2f = Rs. %.2f",
                productName, productId, quantity, price, getTotalPrice());
    }
}
