package com.projects.food_delivery.services;

import com.projects.food_delivery.entities.requests.MenuItemRequest;
import com.projects.food_delivery.entities.requests.RestaurantRequest;
import com.projects.food_delivery.entities.responses.RestaurantByIdResponse;
import com.projects.food_delivery.models.MenuItem;
import com.projects.food_delivery.models.Restaurant;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public interface RestaurantService {

    public ResponseEntity<List<Restaurant>> getRestaurants();

    public ResponseEntity<Restaurant> addRestaurant(RestaurantRequest restaurantRequest);

    public ResponseEntity<MenuItem> addMenuItems(MenuItemRequest menuItemRequest, int restaurantIid);

    public ResponseEntity<RestaurantByIdResponse> getRestaurantById(int id);
}
