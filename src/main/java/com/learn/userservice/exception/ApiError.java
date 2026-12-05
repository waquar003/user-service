package com.learn.userservice.exception;

import org.springframework.http.HttpStatus;

import java.util.Map;

public record ApiError(
        HttpStatus status,
        String message,
        String path,
        Map<String, String> fieldErrors
) {
}
