package com.projects.food_delivery.entities.requests;

import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SignUpRequest {
    private String userName;
    private String password;
    private String email;
    private String mobile;
}
