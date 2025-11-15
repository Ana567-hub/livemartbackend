package com.livemart.backend.controller;

import com.livemart.backend.dto.UserMeDto;
import com.livemart.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1") @RequiredArgsConstructor
public class UserController {
    private final UserService service;

    private Long userIdFromHeader(String header) {
        if (header == null || header.isBlank()) return 1L;
        return Long.parseLong(header);
    }

    @GetMapping("/users/me")
    public UserMeDto me(@RequestHeader(value="X-User-Id", required=false) String userHeader) {
        return service.me(userIdFromHeader(userHeader));
    }
}

