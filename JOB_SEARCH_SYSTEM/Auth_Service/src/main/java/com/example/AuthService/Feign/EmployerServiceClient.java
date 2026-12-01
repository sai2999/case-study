package com.example.AuthService.Feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.AuthService.Dto.EmployerDto;

@FeignClient(name = "EMPLOYER-SERVICE")
public interface EmployerServiceClient {

    @GetMapping("/employers/{id}")
    EmployerDto getEmployerById(@PathVariable("id") Long id);
    
    
    

        @GetMapping("/employers/email/{email}")
        EmployerDto getEmployerByEmail(
                @PathVariable("email") String email);
        
        
        @PostMapping("/employers")
        EmployerDto createEmployer(@RequestBody EmployerDto employerDto);
    
        
        
        
        
        
}