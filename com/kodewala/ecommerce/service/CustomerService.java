package com.kodewala.ecommerce.service;

import com.kodewala.ecommerce.exception.CustomerNotFoundException;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.repository.CustomerRepository;
import java.util.ArrayList;
import java.util.List;

public class CustomerService {
    private final CustomerRepository repo;

    public CustomerService(CustomerRepository repo) { this.repo = repo; }
    public void register(Customer customer) { repo.save(customer); }

    public Customer getById(int customerId) {
        return repo.findById(customerId).orElseThrow(() -> new CustomerNotFoundException(customerId));
    }

    public void updateAddress(int customerId, String newAddress) { getById(customerId).setAddress(newAddress); }
    public List<Customer> getAllCustomers() { return new ArrayList<>(repo.findAll()); }
}
