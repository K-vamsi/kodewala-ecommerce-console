package com.kodewala.ecommerce.model;

import java.util.Objects;

public class Customer {
    private int customerId;
    private String name;
    private String email;
    private String mobile;
    private String address;

    public Customer(int customerId, String name, String email, String mobile, String address) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.mobile = mobile;
        this.address = address;
    }

    public int getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getMobile() { return mobile; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Customer)) return false;
        Customer c = (Customer) o;
        return customerId == c.customerId;
    }

    @Override
    public int hashCode() { return Objects.hash(customerId); }

    @Override
    public String toString() {
        return String.format("Customer #%d | %s | %s | %s | %s",
                customerId, name, email, mobile, address);
    }
}
