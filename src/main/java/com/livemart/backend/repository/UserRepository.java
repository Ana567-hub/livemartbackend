package com.livemart.backend.repository;

import com.livemart.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // login (case-insensitive email lookup)
    Optional<User> findByEmailIgnoreCase(String email);

    // check duplicate (case-insensitive)
    boolean existsByEmailIgnoreCase(String email);

    // Optional: find by auth token (if you store token in user.authToken)
    Optional<User> findByAuthToken(String authToken);
}

