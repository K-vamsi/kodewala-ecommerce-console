package com.kodewala.ecommerce.repository;

import com.kodewala.ecommerce.model.Customer;
import java.util.*;

public class CustomerRepository {
    private final Map<Integer, Customer> customers = new HashMap<>();

    public CustomerRepository() {
        Customer demo = new Customer(1, "Harsha", "harsha@example.com", "9876543210", "Visakhapatnam");
        customers.put(demo.getCustomerId(), demo);
    }

    public void save(Customer customer) { customers.put(customer.getCustomerId(), customer); }
    public Optional<Customer> findById(int id) { return Optional.ofNullable(customers.get(id)); }
    public Collection<Customer> findAll() { return customers.values(); }
}
