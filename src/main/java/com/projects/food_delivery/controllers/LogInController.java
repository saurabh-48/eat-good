package com.projects.food_delivery.controllers;

import com.projects.food_delivery.entities.requests.LogInRequest;
import com.projects.food_delivery.entities.requests.SignUpRequest;
import com.projects.food_delivery.entities.responses.LoginResponse;
import com.projects.food_delivery.models.User;
import com.projects.food_delivery.services.JwtService;
import com.projects.food_delivery.services.LogInService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/api/auth")
public class LogInController {

    @Autowired
    JwtService jwtService;

    @Autowired
    private LogInService logInService;

    @PostMapping("/signup")
    public ResponseEntity<User> signup(@RequestBody SignUpRequest signUpRequest) {
        User registeredUser = logInService.registerUser(signUpRequest);

        return ResponseEntity.ok(registeredUser);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LogInRequest logInRequest) {
        User authenticatedUser = logInService.login(logInRequest);
        String jwtToken = jwtService.generateToken(authenticatedUser);
        LoginResponse loginResponse = new LoginResponse();
        loginResponse.setToken(jwtToken);
        loginResponse.setExpiresIn(jwtService.getExpirationTime());

        return ResponseEntity.ok(loginResponse);
    }

}
