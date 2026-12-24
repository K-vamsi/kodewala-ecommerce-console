package com.kodewala.ecommerce.repository;

import com.kodewala.ecommerce.model.Product;
import java.util.*;

public class ProductRepository {
    private final List<Product> products = new ArrayList<>();
    private final Set<String> categories = new HashSet<>();
    private final Set<String> brands = new HashSet<>();

    public ProductRepository() {
        save(new Product(101, "iPhone 16", "Electronics", "Apple", 79900.0, 10));
        save(new Product(102, "Galaxy S24", "Electronics", "Samsung", 69900.0, 8));
        save(new Product(103, "Air Max 90", "Footwear", "Nike", 9500.0, 15));
        save(new Product(104, "Atomic Habits", "Books", "Penguin", 550.0, 25));
    }

    public void save(Product product) {
        products.removeIf(p -> p.getProductId() == product.getProductId());
        products.add(product);
        rebuildFacets();
    }

    public Optional<Product> findById(int id) {
        return products.stream().filter(p -> p.getProductId() == id).findFirst();
    }

    public List<Product> findAll() { return products; }

    public boolean deleteById(int id) {
        boolean removed = products.removeIf(p -> p.getProductId() == id);
        if (removed) rebuildFacets();
        return removed;
    }

    public Set<String> getCategories() { return Collections.unmodifiableSet(categories); }
    public Set<String> getBrands() { return Collections.unmodifiableSet(brands); }

    private void rebuildFacets() {
        categories.clear();
        brands.clear();
        for (Product p : products) {
            categories.add(p.getCategory());
            brands.add(p.getBrand());
        }
    }
}
