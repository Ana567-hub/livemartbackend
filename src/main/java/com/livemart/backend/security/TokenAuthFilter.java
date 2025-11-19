package com.livemart.backend.security;

import com.livemart.backend.model.UserToken;
import com.livemart.backend.repository.UserTokenRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Instant;
import java.util.Optional;

/**
 * Lightweight token filter:
 *  - SKIPS any /api/v1/auth/** endpoints (register/login)
 *  - reads Authorization: Bearer <token> header only
 *  - sets request attribute "X-Auth-UserId" when valid
 *
 * IMPORTANT: this filter must NOT read the request body or its InputStream.
 */
@Component
@RequiredArgsConstructor
public class TokenAuthFilter extends OncePerRequestFilter {

    private final UserTokenRepository tokens;

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        String path = request.getRequestURI();
        // skip auth endpoints and static resources
        if (path == null) return true;
        path = path.trim();
        if (path.startsWith("/api/v1/auth")) return true;
        if (path.startsWith("/swagger") || path.startsWith("/api-docs") || path.startsWith("/h2-console")) return true;
        return false;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest req,
                                    HttpServletResponse res,
                                    FilterChain chain) throws ServletException, IOException {

        // Only inspect Authorization header — do NOT touch the body/reader/stream
        String auth = req.getHeader("Authorization");
        if (auth != null && auth.startsWith("Bearer ")) {
            String token = auth.substring(7).trim();
            try {
                Optional<UserToken> ut = tokens.findByToken(token);
                if (ut.isPresent()) {
                    UserToken userToken = ut.get();
                    Instant ex = userToken.getExpiresAt();
                    if (ex == null || ex.isAfter(Instant.now())) {
                        // attach user id for downstream code (controllers/services)
                        req.setAttribute("X-Auth-UserId", userToken.getUserId());
                    }
                }
            } catch (Exception ignored) {
                // never fail the request here — just let it pass as anonymous
            }
        }

        chain.doFilter(req, res);
    }
}


