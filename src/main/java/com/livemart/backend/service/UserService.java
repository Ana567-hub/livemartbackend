package com.livemart.backend.service;

import com.livemart.backend.dto.UserMeDto;
import com.livemart.backend.model.User;
import com.livemart.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service @RequiredArgsConstructor
public class UserService {
    private final UserRepository users;

    @Transactional(readOnly = true)
    public UserMeDto me(Long userId) {
        User u = users.findById(userId)
                .orElseThrow(() -> new java.util.NoSuchElementException("user not found"));
        return new UserMeDto(u.getId(), u.getName(), u.getEmail(), u.getRegion(), u.getLoyaltyPoints());
    }
}

