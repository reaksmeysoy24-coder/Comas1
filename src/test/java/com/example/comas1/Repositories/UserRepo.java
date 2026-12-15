package com.example.comas1.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.comas1.Entities.User;

public interface UserRepo extends JpaRepository <User, Long> {
    
}
