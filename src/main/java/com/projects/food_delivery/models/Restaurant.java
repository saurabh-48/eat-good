package com.projects.food_delivery.models;

import com.projects.food_delivery.enums.RestaurantStatus;
import jakarta.persistence.*;
import lombok.*;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "restaurants")
public class Restaurant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    @Column(name = "food_type")
    private String foodType;
    private String address;
    @Column(unique = true, nullable = false, name = "contact_number")
    private String contactNumber;
    private int rating;
    @Enumerated(EnumType.STRING)
    private RestaurantStatus status;
}
