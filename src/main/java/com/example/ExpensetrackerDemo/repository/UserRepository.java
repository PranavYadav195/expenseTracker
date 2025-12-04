package com.example.ExpensetrackerDemo.repository;


import java.util.Optional;

import com.example.ExpensetrackerDemo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}