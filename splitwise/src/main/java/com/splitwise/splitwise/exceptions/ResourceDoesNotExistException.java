package com.splitwise.splitwise.exceptions;

import org.springframework.http.HttpStatus;

public class ResourceDoesNotExistException extends ApiException {
    public ResourceDoesNotExistException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
