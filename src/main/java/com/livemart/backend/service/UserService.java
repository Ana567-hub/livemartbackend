package com.livemart.backend.service;

import com.livemart.backend.dto.UserDto;
import com.livemart.backend.dto.UserUpdateRequest;
import com.livemart.backend.model.User;

import java.util.Optional;

public interface UserService {

    Optional<UserDto> findDtoById(Long id);

    Optional<UserDto> updateUser(Long id, UserUpdateRequest req);

    Optional<User> findByEmail(String email);

    User save(User user);
}


