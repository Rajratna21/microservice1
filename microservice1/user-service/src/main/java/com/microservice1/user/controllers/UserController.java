package com.microservice1.user.controllers;


import com.microservice1.user.model.entity.User;
import com.microservice1.user.model.response.UserResponse;
import com.microservice1.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private UserRepository userRepo;
    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers()
    {
        List<UserResponse> userlist=userRepo.findAll()
                .stream().map(user->
                  UserResponse.builder().id(user.getId())
                          .email(user.getEmail())
                          .phone(user.getPhone())
                          .firstName(user.getFirstName())
                          .lastName(user.getLastName())
                          .address(user.getAddress())
                          .city(user.getCity())
                          .state(user.getState())
                          .country(user.getCountry())
                          .pinCode(user.getPinCode())
                          .role(user.getRole().name())
                          .creationTime(user.getCreationTime()).build()
                ).collect(Collectors.toList());
            return  ResponseEntity.ok(userlist);
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponse>  getCurrentUser(@AuthenticationPrincipal UserDetails userDetails) {
        UserResponse currentUser = (UserResponse) userRepo.findByEmail(userDetails.getUsername()).stream()
                .map(user -> UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .phone(user.getPhone())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                        .address(user.getAddress())
                        .city(user.getCity())
                        .state(user.getState())
                        .country(user.getCountry())
                        .role(user.getRole().name())
                        .pinCode(user.getPinCode())
                        .creationTime(user.getCreationTime()).build()
                );
        return ResponseEntity.ok(currentUser);
    }
}
