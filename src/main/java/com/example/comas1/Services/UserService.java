package com.example.comas1.Services;

import com.example.comas1.Dtos.Requests.SigninRequest;
import com.example.comas1.Dtos.Requests.SignupRequest;
import com.example.comas1.Dtos.Responses.JwtResponse;
import com.example.comas1.Dtos.Responses.UserResponse;
import com.example.comas1.Entities.User;
import com.example.comas1.Exceptions.ValidationException;
import com.example.comas1.Repositories.UserRepo;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {

    private final UserRepo userRepo;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UserService(UserRepo userRepo, JwtService jwtService) {
        this.userRepo = userRepo;
        this.jwtService = jwtService;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public UserResponse signup(SignupRequest request) {
        Map<String, String> errors = new HashMap<>();

        if (!request.isPasswordConfirmed()) {
            errors.put("password", "Passwords do not match");
        }
        if (userRepo.existsByUsername(request.username())) {
            errors.put("username", "Username already exists");
        }
        if (userRepo.existsByEmail(request.email())) {
            errors.put("email", "Email already exists");
        }
        if (!errors.isEmpty()) {
            throw new ValidationException("Validation failed", errors);
        }

        User user = new User(
            request.username(),
            request.email(),
            this.passwordEncoder.encode(request.password())
        );
        userRepo.save(user);

        return new UserResponse(user.getId(), user.getUsername(), user.getEmail());
    }

    public JwtResponse signin(SigninRequest request) {
        User user = userRepo.findByUsernameOrEmail(
            request.usernameOrEmail(),
            request.usernameOrEmail()
        );

        if (user == null || !passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new ValidationException("Validation failed",
                Map.of("usernameOrEmail", "Invalid username/email or password"));
        }

        String token = jwtService.generateToken(user);
        return new JwtResponse(token);
    }
}