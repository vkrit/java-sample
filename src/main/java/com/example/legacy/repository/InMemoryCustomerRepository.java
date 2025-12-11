package com.example.legacy.repository;

import com.example.legacy.model.Customer;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryCustomerRepository {

    private final Map<String, Customer> customers = new ConcurrentHashMap<>();

    public InMemoryCustomerRepository() {
        save(new Customer("C001", "Alice", "GOLD", null, true));
        save(new Customer("C002", "Bob", "SILVER", null, true));
        save(new Customer("C003", "Charlie", "PLATINUM", null, false));
    }

    public Customer save(Customer customer) {
        if (customer == null || customer.getId() == null) {
            throw new IllegalArgumentException("Customer or ID must not be null");
        }
        customers.put(customer.getId(), customer);
        return customer;
    }

    public Optional<Customer> findById(String id) {
        return Optional.ofNullable(customers.get(id));
    }

    public List<Customer> findAll() {
        return new ArrayList<>(customers.values());
    }

    public List<Customer> findActive() {
        List<Customer> result = new ArrayList<>();
        for (Customer c : customers.values()) {
            if (c.isActive()) {
                result.add(c);
            }
        }
        return result;
    }

    public void deleteById(String id) {
        customers.remove(id);
    }

    public void deleteAll() {
        customers.clear();
    }
}
