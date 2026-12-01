package com.example.JobApplication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;


@SpringBootApplication

@EnableFeignClients

public class JobAppServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(
                JobAppServiceApplication.class,
                args);

    }
}
