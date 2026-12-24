package com.kodewala.ecommerce.model;

import java.util.Objects;

public class Product {
    private int productId;
    private String name;
    private String category;
    private String brand;
    private double price;
    private int stockQuantity;

    public Product(int productId, String name, String category, String brand, double price, int stockQuantity) {
        this.productId = productId;
        this.name = name;
        this.category = category;
        this.brand = brand;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public int getProductId() { return productId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(int stockQuantity) { this.stockQuantity = stockQuantity; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product p = (Product) o;
        return productId == p.productId;
    }

    @Override
    public int hashCode() { return Objects.hash(productId); }

    @Override
    public String toString() {
        return String.format("#%d | %s (%s, %s) | Rs. %.2f | Stock: %d",
                productId, name, brand, category, price, stockQuantity);
    }
}
