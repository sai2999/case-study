package com.online_advertisement.user.service;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import com.online_advertisement.DTO.AuthResponse;
import com.online_advertisement.DTO.LoginRequest;
import com.online_advertisement.DTO.RegisterRequest;
import com.online_advertisement.Entity.Role;
import com.online_advertisement.Entity.user;
import com.online_advertisement.Exception.InvalidCredentialsException;
import com.online_advertisement.Exception.UserAlreadyExistsException;
import com.online_advertisement.Repository.UserRepository;
import com.online_advertisement.Security.JwtService;
import com.online_advertisement.Service.AuthService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.security.crypto.password.PasswordEncoder;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AuthService authService;

    @Test
    void testRegisterSuccess() {

        RegisterRequest request = new RegisterRequest();

        request.setUserName("Sahitya");
        request.setEmail("sahitya@gmail.com");
        request.setPassword("Password123");
        request.setContactNo("9876543210");
        request.setAddress("Bangalore");
        request.setRole(Role.ROLE_USER);

        when(userRepository.existsByEmail(
                "sahitya@gmail.com"))
                .thenReturn(false);

        when(passwordEncoder.encode("Password123"))
                .thenReturn("encodedPassword");

        when(jwtService.generateToken(
                "sahitya@gmail.com"))
                .thenReturn("jwt-token");

        AuthResponse response =
                authService.register(request);

        assertNotNull(response);
        assertEquals(
                "jwt-token",
                response.getToken());

        verify(userRepository,
                times(1))
                .save(any(user.class));
    }

    @Test
    void testRegisterEmailAlreadyExists() {

        RegisterRequest request =
                new RegisterRequest();

        request.setEmail("sahitya@gmail.com");

        when(userRepository.existsByEmail(
                "sahitya@gmail.com"))
                .thenReturn(true);

        assertThrows(
                UserAlreadyExistsException.class,
                () -> authService.register(request));
    }

    @Test
    void testLoginSuccess() {

        LoginRequest request =
                new LoginRequest();

        request.setEmail("sahitya@gmail.com");
        request.setPassword("Password123");

        user testUser = new user();

        testUser.setEmail("sahitya@gmail.com");
        testUser.setPassword("encodedPassword");

        when(userRepository.findByEmail(
                "sahitya@gmail.com"))
                .thenReturn(Optional.of(testUser));

        when(passwordEncoder.matches(
                "Password123",
                "encodedPassword"))
                .thenReturn(true);

        when(jwtService.generateToken(
                "sahitya@gmail.com"))
                .thenReturn("jwt-token");

        AuthResponse response =
                authService.login(request);

        assertNotNull(response);
        assertEquals(
                "jwt-token",
                response.getToken());
    }

    @Test
    void testLoginInvalidEmail() {

        LoginRequest request =
                new LoginRequest();

        request.setEmail("wrong@gmail.com");
        request.setPassword("Password123");

        when(userRepository.findByEmail(
                "wrong@gmail.com"))
                .thenReturn(Optional.empty());

        assertThrows(
                InvalidCredentialsException.class,
                () -> authService.login(request));
    }

    @Test
    void testLoginInvalidPassword() {

        LoginRequest request =
                new LoginRequest();

        request.setEmail("sahitya@gmail.com");
        request.setPassword("wrongPassword");

        user testUser = new user();

        testUser.setEmail("sahitya@gmail.com");
        testUser.setPassword("encodedPassword");

        when(userRepository.findByEmail(
                "sahitya@gmail.com"))
                .thenReturn(Optional.of(testUser));

        when(passwordEncoder.matches(
                "wrongPassword",
                "encodedPassword"))
                .thenReturn(false);

        assertThrows(
                InvalidCredentialsException.class,
                () -> authService.login(request));
    }
}
