package com.projects.food_delivery.controllers;

import com.projects.food_delivery.entities.requests.OrderRequest;
import com.projects.food_delivery.models.Order;
import com.projects.food_delivery.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/api/orders")
public class OrderController {

    @Autowired
    OrderService orderService;

    @PostMapping("")
    public ResponseEntity<Order> createOrder(@RequestBody List<OrderRequest> orderRequest, @RequestParam("user_id") Integer userId){
        return orderService.createOrder(orderRequest, userId);
    }
}
