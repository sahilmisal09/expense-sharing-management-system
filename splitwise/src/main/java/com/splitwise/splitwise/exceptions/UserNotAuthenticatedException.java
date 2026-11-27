package com.splitwise.splitwise.exceptions;

import org.springframework.http.HttpStatus;

public class UserNotAuthenticatedException extends ApiException {
    public UserNotAuthenticatedException(String message) {
        super(message,HttpStatus.NOT_FOUND);
    }
}
