package com.projects.food_delivery.entities.requests;

import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MenuItemRequest {
    private String name;
    private Double price;
    private String description;
    private String cuisineType;
    private String foodType;
}
