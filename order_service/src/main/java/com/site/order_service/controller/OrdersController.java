package com.site.order_service.controller;

import com.site.order_service.entity.Orders;
import com.site.order_service.service.OrdersService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrdersController {

    private final OrdersService ordersService;

    public OrdersController(OrdersService ordersService) {
        this.ordersService = ordersService;
    }

    @PostMapping
    public Orders createOrder(@RequestBody Orders order) {
        return ordersService.createOrder(order);
    }

    @GetMapping
    public List<Orders> getAllOrders() {
        return ordersService.getAllOrders();
    }

    @GetMapping("/customer/{customerId}")
    public List getOrdersByCustomerId(@PathVariable Long customerId) {
        return ordersService.getOrdersByCustomerId(customerId);
    }
}