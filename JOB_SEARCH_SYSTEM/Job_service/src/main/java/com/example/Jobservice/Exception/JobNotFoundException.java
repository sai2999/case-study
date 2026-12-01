package com.example.Jobservice.Exception;

public class JobNotFoundException extends RuntimeException {

    public JobNotFoundException(String message) {

        super(message);
    }
}