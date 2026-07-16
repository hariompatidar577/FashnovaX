package com.FashnovaX.application.repository;

import com.FashnovaX.application.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Spring Boot apne aap iska SQL (SELECT * FROM users WHERE email = ?) bana lega!
    Optional<User> findByEmail(String email);

    // Check karne ke liye ki email already registered toh nahi hai
    boolean existsByEmail(String email);
}
