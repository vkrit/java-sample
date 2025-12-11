package com.example.legacy.service;

import com.example.legacy.model.Customer;
import com.example.legacy.repository.InMemoryCustomerRepository;
import com.example.legacy.util.DateUtils;

import java.time.LocalDate;
import java.util.*;

public class CustomerService {

    private final InMemoryCustomerRepository repository;

    public CustomerService(InMemoryCustomerRepository repository) {
        this.repository = repository;
    }

    public Map<String, Object> processCustomerOrder(
            String customerId,
            double orderAmount,
            LocalDate customerDob,
            boolean printDebugInfo
    ) {
        Map<String, Object> result = new HashMap<>();

        if (customerId == null || customerId.trim().isEmpty()) {
            result.put("status", "ERROR");
            result.put("message", "Customer ID is required");
            return result;
        }

        Optional<Customer> customerOpt = repository.findById(customerId);
        if (!customerOpt.isPresent()) {
            result.put("status", "ERROR");
            result.put("message", "Customer not found");
            return result;
        }

        Customer customer = customerOpt.get();
        if (!customer.isActive()) {
            result.put("status", "ERROR");
            result.put("message", "Customer is inactive");
            return result;
        }

        if (customerDob != null) {
            int age = DateUtils.calculateAge(customerDob);
            if (age < 18) {
                result.put("status", "ERROR");
                result.put("message", "Customer must be at least 18 years old");
                return result;
            }
        }

        double discountPercentage = 0.0;
        if ("GOLD".equalsIgnoreCase(customer.getTier())) {
            discountPercentage = 0.10;
        } else if ("PLATINUM".equalsIgnoreCase(customer.getTier())) {
            discountPercentage = 0.20;
        } else if ("SILVER".equalsIgnoreCase(customer.getTier())) {
            discountPercentage = 0.05;
        }

        if (orderAmount > 1000 && discountPercentage < 0.15) {
            discountPercentage += 0.03;
        }

        double discountAmount = orderAmount * discountPercentage;
        double finalAmount = orderAmount - discountAmount;

        if (printDebugInfo) {
            System.out.println("Processing order for customer: " + customer.getId());
            System.out.println("Tier: " + customer.getTier());
            System.out.println("Original amount: " + orderAmount);
            System.out.println("Discount: " + discountAmount);
            System.out.println("Final amount: " + finalAmount);
        }

        result.put("status", "OK");
        result.put("finalAmount", finalAmount);
        result.put("discountApplied", discountAmount);
        result.put("discountPercentage", discountPercentage);
        result.put("customerTier", customer.getTier());
        result.put("customerId", customer.getId());

        return result;
    }
}
