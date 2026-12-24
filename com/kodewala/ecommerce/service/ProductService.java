package com.kodewala.ecommerce.service;

import com.kodewala.ecommerce.exception.ProductNotFoundException;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.repository.ProductRepository;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ProductService {
    private final ProductRepository repo;

    public ProductService(ProductRepository repo) { this.repo = repo; }
    public void addProduct(Product product) { repo.save(product); }

    public List<Product> getAllProductsSortedByPrice() {
        return repo.findAll().stream()
                .sorted(Comparator.comparingDouble(Product::getPrice))
                .collect(Collectors.toList());
    }

    public Product getById(int productId) {
        return repo.findById(productId).orElseThrow(() -> new ProductNotFoundException(productId));
    }

    public void updateProduct(int id, String name, String category, String brand, double price, int stock) {
        Product existing = getById(id);
        existing.setName(name);
        existing.setCategory(category);
        existing.setBrand(brand);
        existing.setPrice(price);
        existing.setStockQuantity(stock);
        repo.save(existing);
    }

    public void deleteProduct(int id) {
        if (!repo.deleteById(id)) throw new ProductNotFoundException(id);
    }

    public List<Product> search(String name, String category, String brand, Double minPrice, Double maxPrice) {
        return repo.findAll().stream()
                .filter(p -> name == null || name.isBlank() || p.getName().toLowerCase().contains(name.toLowerCase()))
                .filter(p -> category == null || category.isBlank() || p.getCategory().equalsIgnoreCase(category))
                .filter(p -> brand == null || brand.isBlank() || p.getBrand().equalsIgnoreCase(brand))
                .filter(p -> minPrice == null || p.getPrice() >= minPrice)
                .filter(p -> maxPrice == null || p.getPrice() <= maxPrice)
                .sorted(Comparator.comparingDouble(Product::getPrice))
                .collect(Collectors.toList());
    }
}
