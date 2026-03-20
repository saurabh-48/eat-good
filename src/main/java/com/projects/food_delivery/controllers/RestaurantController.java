package com.projects.food_delivery.controllers;

import com.projects.food_delivery.entities.requests.MenuItemRequest;
import com.projects.food_delivery.entities.requests.RestaurantRequest;
import com.projects.food_delivery.entities.responses.RestaurantByIdResponse;
import com.projects.food_delivery.models.MenuItem;
import com.projects.food_delivery.models.Restaurant;
import com.projects.food_delivery.services.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/api/restaurants")
public class RestaurantController {

    @Autowired
    private RestaurantService restaurantService;

    @GetMapping("/")
    public ResponseEntity<List<Restaurant>> getRestaurants() {
        return restaurantService.getRestaurants();
    }

    @PostMapping("/")
    public ResponseEntity<Restaurant> addRestaurant(@RequestBody RestaurantRequest restaurantRequest) {
        return restaurantService.addRestaurant(restaurantRequest);
    }

    @PostMapping("/menu-items/{id}")
    public ResponseEntity<MenuItem> addMenuItems(@RequestBody MenuItemRequest menuItemRequest, @PathVariable int id) {
        return restaurantService.addMenuItems(menuItemRequest, id);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RestaurantByIdResponse> getRestaurant(@PathVariable int id) {
        return restaurantService.getRestaurantById(id);
    }
}
