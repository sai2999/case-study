package com.example.apigateway.config;



import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRoutes(
            RouteLocatorBuilder builder) {

        return builder.routes()
        		
        		

        		// Auth Service
        		  .route("auth-service",
        		         r -> r.path("/api/auth/**")
        		                .uri("lb://AUTH-SERVICE"))


                // Employer Service
                .route("employer-service",
                        r -> r.path("/employers/**")
                                .uri("lb://EMPLOYER-SERVICE"))

                // JobSeeker Service
                .route("jobseeker-service",
                        r -> r.path("/jobseekers/**")
                                .uri("lb://JobSeeker-SERVICE"))

                // Job Service
                .route("job-service",
                        r -> r.path("/jobs/**")
                                .uri("lb://JOB-SERVICE"))

                // Job Application Service
                .route("jobapplication-service",
                        r -> r.path("/applications/**")
                                .uri("lb://JobApplication-SERVICE"))

                // Message Service
                .route("message-service",
                        r -> r.path("/messages/**")
                                .uri("lb://MESSAGE-SERVICE"))

                // Favorite Service
                .route("favorite-service",
                        r -> r.path("/favorites/**")
                                .uri("lb://FAVORITE-SERVICE"))

                .build();
    }
}
