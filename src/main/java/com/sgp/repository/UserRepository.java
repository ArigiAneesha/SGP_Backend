package com.sgp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sgp.entity.User;

import java.util.Optional;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Check if an email is already registered
    boolean existsByEmail(String email);

    // Find a user by email (needed for JWT + controller)
    Optional<User> findByEmail(String email);

    // Get latest 5 registered users (used in admin dashboard)
    List<User> findTop5ByOrderByCreatedAtDesc();
}