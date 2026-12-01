package com.example.Jobseeker.Exception;



public class JobseekerNotFoundException
        extends RuntimeException {

    public JobseekerNotFoundException(String message) {
        super(message);
    }
}