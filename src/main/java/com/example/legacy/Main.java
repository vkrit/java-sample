package com.example.legacy;

import com.example.legacy.repository.InMemoryCustomerRepository;
import com.example.legacy.service.CustomerService;

import java.time.LocalDate;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        InMemoryCustomerRepository repo = new InMemoryCustomerRepository();
        CustomerService service = new CustomerService(repo);

        Map<String, Object> result = service.processCustomerOrder(
                "C001",
                1200.0,
                LocalDate.of(1990, 1, 1),
                true
        );

        System.out.println("Result map: " + result);
    }
}

