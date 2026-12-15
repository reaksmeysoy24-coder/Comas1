package com.example.comas1.Controller;

import com.example.comas1.Dtos.Requests.SignupRequest;
import com.example.comas1.Entities.User;
import com.example.comas1.Services.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signup")
    public ResponseEntity<User> signup(@Valid @RequestBody SignupRequest request) {
        User createdUser = userService.signup(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
    }
}