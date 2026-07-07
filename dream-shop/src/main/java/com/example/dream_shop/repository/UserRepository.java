package com.example.dream_shop.repository;

import com.example.dream_shop.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);


    User findByEmail(String email);
}
