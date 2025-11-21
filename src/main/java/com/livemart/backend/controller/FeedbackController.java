package com.livemart.backend.controller;

import com.livemart.backend.dto.FeedbackRequest;
import com.livemart.backend.dto.FeedbackResponse;
import com.livemart.backend.service.FeedbackService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class FeedbackController {

    private final FeedbackService feedbackService;

    /**
     * POST /api/v1/feedback
     *
     * This method supports two ways to identify the user:
     *  - Prefer JWT: provide Authorization: Bearer <token> and your TokenAuthFilter should populate Principal.getName()
     *    with the numeric userId or email. If it's email, your FeedbackService should look up the user by email.
     *  - For quick local testing you can provide X-User-Id header (numeric id).
     *
     * The controller will try X-User-Id header first (dev shortcut), then fallback to Principal.
     */
    @PostMapping("/feedback")
    public ResponseEntity<?> postFeedback(
            Principal principal,
            @RequestHeader(value = "X-User-Id", required = false) Long xUserId,
            @Valid @RequestBody FeedbackRequest req
    ) {
        // find userId: prefer X-User-Id (dev), else try Principal
        Long userId = null;
        if (xUserId != null) {
            userId = xUserId;
        } else if (principal != null) {
            // If your principal.getName() returns numeric id:
            try {
                userId = Long.valueOf(principal.getName());
            } catch (NumberFormatException e) {
                // If principal contains email, FeedbackService should accept email or you must look up User -> id
                // Return 400 with clear error so caller knows to provide X-User-Id or a valid token mapping
                return ResponseEntity.badRequest().body(Map.of(
                        "message", "Cannot determine user id from principal. Provide X-User-Id header or a token whose principal name is numeric user id.",
                        "error", "invalid_principal"
                ));
            }
        } else {
            // no auth provided
            return ResponseEntity.status(401).body(Map.of(
                    "message", "Provide Authorization Bearer <token> or X-User-Id header",
                    "error", "unauthenticated"
            ));
        }

        FeedbackResponse dto = feedbackService.create(userId, req);
        // return 201 Created with created feedback
        return ResponseEntity.status(201).body(dto);
    }

    @GetMapping("/products/{productId}/feedback")
    public ResponseEntity<List<FeedbackResponse>> listFeedback(@PathVariable Long productId) {
        return ResponseEntity.ok(feedbackService.listForProduct(productId));
    }
}
