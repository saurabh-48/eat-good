package com.projects.food_delivery.services;

import com.projects.food_delivery.entities.requests.OrderRequest;
import com.projects.food_delivery.models.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface OrderService {
    ResponseEntity<Order> createOrder(List<OrderRequest> orderRequest, Integer userId);
}
