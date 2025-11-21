package com.livemart.backend.controller;

import com.livemart.backend.dto.UserDto;
import com.livemart.backend.dto.UserUpdateRequest;
import com.livemart.backend.model.User;
import com.livemart.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/users/me")
    public ResponseEntity<?> getMe(
            Principal principal,
            @RequestHeader(value = "X-User-Id", required = false) String xUserId
    ) {
        Long userId = extractUserId(principal, xUserId);

        if (userId == null) {
            return ResponseEntity.status(401).body(Map.of(
                    "error", "unauthenticated",
                    "message", "Provide Authorization Bearer <token> or X-User-Id header"
            ));
        }

        Optional<UserDto> dto = userService.findDtoById(userId);

        return dto.<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(404).body(Map.of(
                        "error", "not_found",
                        "message", "User not found"
                )));
    }


    @PutMapping("/users/me")
    public ResponseEntity<?> updateMe(
            Principal principal,
            @RequestHeader(value = "X-User-Id", required = false) String xUserId,
            @RequestBody UserUpdateRequest req
    ) {
        Long userId = extractUserId(principal, xUserId);

        if (userId == null) {
            return ResponseEntity.status(401).body(Map.of(
                    "error", "unauthenticated",
                    "message", "Provide Authorization Bearer <token> or X-User-Id header"
            ));
        }

        try {
            Optional<UserDto> updated = userService.updateUser(userId, req);
            return updated.<ResponseEntity<?>>map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.status(404).body(Map.of(
                            "error", "not_found",
                            "message", "User not found"
                    )));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "error", "bad_request",
                    "message", e.getMessage()
            ));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body(Map.of(
                    "error", "server_error",
                    "message", e.getMessage()
            ));
        }
    }


    private Long extractUserId(Principal principal, String xUserId) {

        if (principal != null && principal.getName() != null) {
            try {
                return Long.valueOf(principal.getName());
            } catch (NumberFormatException ignore) { }
        }

        if (xUserId != null && !xUserId.isBlank()) {
            try {
                return Long.valueOf(xUserId.trim());
            } catch (NumberFormatException ignore) { }
        }

        return null;
    }
}




