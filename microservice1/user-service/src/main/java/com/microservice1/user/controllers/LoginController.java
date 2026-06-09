package com.microservice1.user.controllers;

import com.microservice1.user.model.request.LoginRequest;
import com.microservice1.user.model.request.RegisterRequest;
import com.microservice1.user.model.response.LoginResponse;
import com.microservice1.user.service.LoginService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class LoginController {

    private LoginService loginService;

    @PostMapping("/register")
    public ResponseEntity<LoginResponse> register(@RequestBody RegisterRequest request)
    {
        return  ResponseEntity.ok(loginService.registerUser(request));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request)
    {
        return ResponseEntity.ok(loginService.loginUser(request));
    }

}
