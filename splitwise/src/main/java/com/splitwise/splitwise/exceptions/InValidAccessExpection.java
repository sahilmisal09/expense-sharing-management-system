package com.splitwise.splitwise.exceptions;

import org.springframework.http.HttpStatus;

public class InValidAccessExpection extends ApiException {
    public InValidAccessExpection(String message) {

        super(message, HttpStatus.CONFLICT);
    }
}
