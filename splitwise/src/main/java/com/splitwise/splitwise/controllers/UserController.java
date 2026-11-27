package com.splitwise.splitwise.controllers;

import com.splitwise.splitwise.dtos.UserResponse;
import com.splitwise.splitwise.dtos.request.UserLoginRequest;
import com.splitwise.splitwise.dtos.response.*;
import com.splitwise.splitwise.dtos.request.UserSignupRequest;
import com.splitwise.splitwise.entites.User;
import com.splitwise.splitwise.payloads.ApiResponse;
import com.splitwise.splitwise.services.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/v1/users")
public class UserController {

    private UserService userService;
    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<UserResponse>>signup(@RequestBody @Valid UserSignupRequest userSignupRequest){
        final User newUser = userService.createUser(userSignupRequest);
        UserResponse responseDto = new UserResponse(newUser.getId(),newUser.getName(), newUser.getEmail());
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("User signed up successfully",responseDto));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<UserResponse>>login(@RequestBody @Valid UserLoginRequest userLoginRequest){
        final User user = userService.login(userLoginRequest);
        UserResponse userResponse
                = new UserResponse(user.getId(),user.getName(),user.getEmail());
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .body(ApiResponse.success("Login Successfully",userResponse));
    }


}
