package com.projects.food_delivery.entities.responses;

import com.projects.food_delivery.models.MenuItem;
import com.projects.food_delivery.models.Restaurant;
import lombok.*;

import java.util.List;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantByIdResponse {
    private Restaurant restaurant;
    private List<MenuItem> menuItems;
}
