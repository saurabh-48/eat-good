package com.projects.food_delivery.services.impl;

import com.projects.food_delivery.entities.requests.LogInRequest;
import com.projects.food_delivery.entities.requests.SignUpRequest;
import com.projects.food_delivery.models.User;
import com.projects.food_delivery.repositories.UserRepository;
import com.projects.food_delivery.services.LogInService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class LogInServiceImpl implements LogInService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Override
    public User registerUser(SignUpRequest signUpRequest) {
        User user = new User();
        user.setPassword(passwordEncoder.encode(signUpRequest.getPassword()));
        user.setUserName(signUpRequest.getUserName());
        user.setEmail(signUpRequest.getEmail());
        user.setMobile(signUpRequest.getMobile());
        userRepository.save(user);
        return user;
    }

    @Override
    public User login(LogInRequest logInRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        logInRequest.getEmail(),
                        logInRequest.getPassword()
                )
        );
        return userRepository.findByEmail(logInRequest.getEmail())
                .orElseThrow();
    }
}
