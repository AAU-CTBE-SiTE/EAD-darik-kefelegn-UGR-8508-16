package com.site.order_service.repo;

import com.site.order_service.entity.Orders;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface OrdersRepo extends MongoRepository<Orders, String> {
    List<Orders> findByCustomerId(Long customerId);
}
