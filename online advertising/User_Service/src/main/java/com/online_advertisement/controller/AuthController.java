package com.online_advertisement.controller;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.online_advertisement.DTO.ApiResponse;
import com.online_advertisement.DTO.AuthResponse;
import com.online_advertisement.DTO.LoginRequest;
import com.online_advertisement.DTO.RegisterRequest;
import com.online_advertisement.Service.AuthService;

import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthResponse>>
    register(
            @Valid @RequestBody RegisterRequest request){
    	
    	System.out.println(request.getAddress());
        System.out.println(request.getUserName());


        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        201,
                        "User Registered Successfully",
                        authService.register(request)));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>>
    login(
            @Valid @RequestBody LoginRequest request){

        return ResponseEntity.ok(
                new ApiResponse<>(
                        200,
                        "Login Successful",
                        authService.login(request)));
    }
}