package com.example.ead.order;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final CustomerOrderRepository repository;

    public OrderController(CustomerOrderRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<CustomerOrder> allOrders() {
        return repository.findAll();
    }

    @GetMapping("/customer/{customerId}")
    public List<CustomerOrder> ordersByCustomer(@PathVariable String customerId) {
        return repository.findByCustomerId(customerId);
    }
}