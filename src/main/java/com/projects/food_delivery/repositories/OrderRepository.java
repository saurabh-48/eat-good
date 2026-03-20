package com.projects.food_delivery.repositories;

import com.projects.food_delivery.models.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Integer> {
}
