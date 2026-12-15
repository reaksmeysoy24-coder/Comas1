package com.example.comas1.Services;

import org.springframework.stereotype.Service;
@Service
public class UserService {
    
    
    // @PostMapping("/Signup")
    public String signup() {
        return "User created successfully";
    }
    
}
