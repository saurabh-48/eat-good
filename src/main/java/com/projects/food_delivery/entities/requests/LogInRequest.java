package com.projects.food_delivery.entities.requests;

import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LogInRequest {
    private String email;
    private String userName;
    private String password;
}
