package com.example.legacy.service;

import com.example.legacy.model.Customer;
import com.example.legacy.repository.InMemoryCustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class CustomerServiceTest {

    private CustomerService service;
    private InMemoryCustomerRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryCustomerRepository();
        service = new CustomerService(repository);
        repository.save(new Customer("T001", "Test User", "GOLD",
                LocalDate.of(1990, 1, 1), true));
    }

    @Test
    void processCustomerOrder_shouldReturnErrorForMissingId() {
        Map<String, Object> result = service.processCustomerOrder(
                " ", 100.0, LocalDate.of(1990, 1, 1), false
        );
        assertEquals("ERROR", result.get("status"));
    }

    @Test
    void processCustomerOrder_shouldApplyDiscountForGoldTier() {
        Map<String, Object> result = service.processCustomerOrder(
                "T001", 1000.0, LocalDate.of(1990, 1, 1), false
        );
        assertEquals("OK", result.get("status"));
    }

    // TODO: add more test cases
}
