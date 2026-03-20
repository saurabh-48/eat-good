package com.projects.food_delivery.services.impl;

import com.projects.food_delivery.entities.requests.MenuItemRequest;
import com.projects.food_delivery.entities.requests.RestaurantRequest;
import com.projects.food_delivery.entities.responses.RestaurantByIdResponse;
import com.projects.food_delivery.models.MenuItem;
import com.projects.food_delivery.models.Restaurant;
import com.projects.food_delivery.repositories.MenuItemRepository;
import com.projects.food_delivery.repositories.RestaurantRepository;
import com.projects.food_delivery.services.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantServiceImpl implements RestaurantService {

    @Autowired
    RestaurantRepository restaurantRepository;

    @Autowired
    MenuItemRepository menuItemRepository;

    @Override
    public ResponseEntity<List<Restaurant>> getRestaurants() {
        try{
            List<Restaurant> restaurants = restaurantRepository.findAll();
            return new ResponseEntity<>(restaurants, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public ResponseEntity<Restaurant> addRestaurant(RestaurantRequest restaurantRequest) {
        try{
            Restaurant restaurant = new Restaurant();
            restaurant.setName(restaurantRequest.getName());
            restaurant.setAddress(restaurantRequest.getAddress());
            restaurant.setRating(restaurantRequest.getRating());
            restaurant.setFoodType(restaurantRequest.getFoodType());
            restaurant.setStatus(restaurantRequest.getStatus());
            restaurant.setContactNumber(restaurantRequest.getContactNumber());
            Restaurant newRestaurant = restaurantRepository.save(restaurant);
            return new ResponseEntity<>(newRestaurant, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public ResponseEntity<MenuItem> addMenuItems(MenuItemRequest menuItemRequest, int restaurantIid) {
        try{
            MenuItem menuItem = new MenuItem();
            Restaurant restaurant = restaurantRepository.findById(restaurantIid).get();
            menuItem.setName(menuItemRequest.getName());
            menuItem.setCuisineType(menuItemRequest.getCuisineType());
            menuItem.setPrice(menuItemRequest.getPrice());
            menuItem.setRestaurant(restaurant);
            menuItem.setFoodType(menuItemRequest.getFoodType());
            menuItem.setDescription(menuItemRequest.getDescription());
            menuItemRepository.save(menuItem);

            return new ResponseEntity<>(menuItem, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST) ;
        }
    }

    @Override
    public ResponseEntity<RestaurantByIdResponse> getRestaurantById(int id) {
        try{
            Restaurant restaurant = restaurantRepository.findById(id).get();
            List<MenuItem> menuItems = menuItemRepository.findAllByRestaurantId(id);
            RestaurantByIdResponse restaurantByIdResponse = new RestaurantByIdResponse();
            restaurantByIdResponse.setRestaurant(restaurant);
            restaurantByIdResponse.setMenuItems(menuItems);
            return new ResponseEntity<>(restaurantByIdResponse, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
