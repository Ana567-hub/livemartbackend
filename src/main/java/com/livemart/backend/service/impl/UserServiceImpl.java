package com.livemart.backend.service.impl;

import com.livemart.backend.dto.UserDto;
import com.livemart.backend.dto.UserUpdateRequest;
import com.livemart.backend.model.User;
import com.livemart.backend.repository.UserRepository;
import com.livemart.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository users;

    @Override
    public Optional<UserDto> findDtoById(Long id) {
        return users.findById(id)
                .map(User::toDto);
    }

    @Override
    public Optional<UserDto> updateUser(Long id, UserUpdateRequest req) {

        return users.findById(id).map(user -> {

            if (req.getName() != null && !req.getName().isBlank()) {
                user.setName(req.getName().trim());
            }

            if (req.getRegion() != null && !req.getRegion().isBlank()) {
                user.setRegion(req.getRegion().trim());
            }

            if (req.getRole() != null) {
                try {
                    User.Role newRole = User.Role.valueOf(req.getRole().toUpperCase());
                    user.setRole(newRole);
                } catch (IllegalArgumentException e) {
                    throw new IllegalArgumentException(
                            "role must be CUSTOMER, RETAILER, or WHOLESALER"
                    );
                }
            }

            users.save(user);
            return user.toDto();
        });
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return users.findByEmailIgnoreCase(email);
    }

    @Override
    public User save(User user) {
        return users.save(user);
    }
}



