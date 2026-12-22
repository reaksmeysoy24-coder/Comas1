package com.example.comas1.Repositories;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.comas1.Entities.User;

public interface UserRepo extends JpaRepository<User, Long> {
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    Optional<User> findByEmail(String email);
    User findByUsernameOrEmail(String username, String email);
}