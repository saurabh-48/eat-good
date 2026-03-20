package com.projects.food_delivery.services;

import com.projects.food_delivery.entities.requests.LogInRequest;
import com.projects.food_delivery.entities.requests.SignUpRequest;
import com.projects.food_delivery.models.User;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public interface LogInService {
    public User registerUser(SignUpRequest signUpRequest);

    public User login(LogInRequest logInRequest);
}
