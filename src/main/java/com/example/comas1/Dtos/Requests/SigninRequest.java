package com.example.comas1.Dtos.Requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SigninRequest( 
    @NotBlank(message = "Username or Email cannot be blank")
    String usernameOrEmail,
    @NotBlank(message = "Password cannot be blank")
    @Size(min = 6, max = 18, message = "Password must be between 6 and 18 charaters")
    String password
) {

    
}
