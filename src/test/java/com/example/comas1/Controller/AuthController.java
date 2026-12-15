package com.example.comas1.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.comas1.Services.UserService;

@RestController
@RequestMapping("/api/auth")


class AuthController {
    final private UserService userService;

    public AuthController(UserService userService){
        this.userService = userService;
    }
    @PostMapping("/signup")
    public String signup(){
        return userService.signup();
    }
    
}