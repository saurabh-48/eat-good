package com.projects.food_delivery.entities.requests;

import com.projects.food_delivery.enums.RestaurantStatus;
import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantRequest {
    private String name;
    private String foodType;
    private String address;
    private String contactNumber;
    private int rating;
    private RestaurantStatus status;
}
