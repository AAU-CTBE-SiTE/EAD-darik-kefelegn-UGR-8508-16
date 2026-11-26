package com.site.order_service.service;

import com.site.order_service.entity.Orders;
import com.site.order_service.repo.OrdersRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrdersService {

    private final OrdersRepo ordersRepo;

    public OrdersService(OrdersRepo ordersRepo) {
        this.ordersRepo = ordersRepo;
    }

    public Orders createOrder(Orders order) {
        return ordersRepo.save(order);
    }

    public List<Orders> getAllOrders() {
        return ordersRepo.findAll();
    }

    public List<Orders> getOrdersByCustomerId(Long customerId) {
        return ordersRepo.findByCustomerId(customerId);
    }
}