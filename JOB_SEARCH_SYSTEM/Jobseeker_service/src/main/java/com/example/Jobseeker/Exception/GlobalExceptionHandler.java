package com.example.Jobseeker.Exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import feign.FeignException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log =
            LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(JobseekerNotFoundException.class)
    public ResponseEntity<String> handleNotFound(
            JobseekerNotFoundException ex) {

        log.error("JobseekerNotFoundException occurred: {}",
                ex.getMessage());

        return new ResponseEntity<>(
                ex.getMessage(),
                HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException(
            RuntimeException ex) {

        log.error("RuntimeException occurred: {}",
                ex.getMessage());

        return new ResponseEntity<>(
                ex.getMessage(),
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(
            Exception ex) {

        log.error("Unexpected exception occurred", ex);

        return new ResponseEntity<>(
                ex.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(FeignException.class)
    public ResponseEntity<String> handleFeignException(
            FeignException ex) {

        log.error(
                "FeignException occurred. Status: {}, Message: {}",
                ex.status(),
                ex.getMessage());

        return new ResponseEntity<>(
                ex.contentUTF8(),
                HttpStatus.valueOf(ex.status()));
    }
}