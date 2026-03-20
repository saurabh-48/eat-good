package com.projects.food_delivery.repositories;

import com.projects.food_delivery.models.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, Integer> {
    public List<MenuItem> findAllByRestaurantId(Integer id);
}
