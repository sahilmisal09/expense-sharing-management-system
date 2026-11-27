package com.splitwise.splitwise.services;
import com.splitwise.splitwise.dtos.request.UserLoginRequest;
import com.splitwise.splitwise.entites.User;

import com.splitwise.splitwise.dtos.request.UserSignupRequest;

public interface UserService {
    User createUser(UserSignupRequest userSignupRequest);
    User login(UserLoginRequest userLoginRequest);
}
