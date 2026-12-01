package com.online_advertisement.Service;


import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.online_advertisement.DTO.AuthResponse;
import com.online_advertisement.DTO.LoginRequest;
import com.online_advertisement.DTO.RegisterRequest;
import com.online_advertisement.Entity.user;
import com.online_advertisement.Exception.InvalidCredentialsException;
import com.online_advertisement.Exception.UserAlreadyExistsException;
import com.online_advertisement.Repository.UserRepository;
import com.online_advertisement.Security.JwtService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;




@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    
    private static final Logger log =
            LoggerFactory.getLogger(AuthService.class);
    
    public AuthService(UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

       this.userRepository = userRepository;
       this.passwordEncoder = passwordEncoder;
       this.jwtService = jwtService;
     }

    public AuthResponse register(RegisterRequest request) {

        if(userRepository.existsByEmail(
                request.getEmail())) {

            throw new UserAlreadyExistsException(
                    "Email already exists");
        }

        user user = new user();

        user.setUserName(request.getUserName());
        user.setEmail(request.getEmail());
        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()));

        user.setContactNo(request.getContactNo());
        user.setAddress(request.getAddress());
        user.setRole(request.getRole());

        userRepository.save(user);

        log.info("User Registered Successfully");

        String token =
                jwtService.generateToken(
                        user.getEmail());
        return new AuthResponse(
                token,
                user.getRole(),
                user.getUserId()

                
        );

    }

    public AuthResponse login(LoginRequest request) {

        user user = userRepository.findByEmail(
                request.getEmail())
                .orElseThrow(() ->
                        new InvalidCredentialsException(
                                "Invalid Email"));

        if(!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new InvalidCredentialsException(
                    "Invalid Password");
        }

        String token =
                jwtService.generateToken(
                        user.getEmail());
        return new AuthResponse(
                token,
                user.getRole(),
                user.getUserId()
        );

    }
}