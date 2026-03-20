package com.projects.food_delivery.entities.requests;

import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequest {
    private Integer menuItemId;
    private Integer quantity;
}
