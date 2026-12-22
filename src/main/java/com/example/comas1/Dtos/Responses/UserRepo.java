package com.example.comas1.Dtos.Responses;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.comas1.Entities.User;

public interface UserRepo extends JpaRepository<User, Long> {

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    boolean existsByUsernameOrEmail(String username, String email);

    User findByUsernameOrEmail(String username, String email);
}