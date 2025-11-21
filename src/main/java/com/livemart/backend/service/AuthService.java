

package com.livemart.backend.service;

import com.livemart.backend.dto.AuthResponse;
import com.livemart.backend.model.User;

public interface AuthService {

    AuthResponse register(String name,
                          String email,
                          String password,
                          User.Role role,
                          String region);

    AuthResponse login(String email, String password);

    String generateToken(Long userId);
}
