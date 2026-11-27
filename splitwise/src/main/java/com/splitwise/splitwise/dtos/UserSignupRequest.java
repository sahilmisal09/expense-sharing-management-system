package com.splitwise.splitwise.dtos.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserSignupRequest(
        @NotBlank(message = "Password can not  be blank")
        String name,
        @Email(message = "Email format isn't correct")
        @NotBlank(message = "Password can not  be blank")
        String email,
        @NotBlank(message = "Password can not  be blank")
        @Size(min = 8, max = 30,message = "Password should be more than 8 and less than 30")
        String password
) {
}
