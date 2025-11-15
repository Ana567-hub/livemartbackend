package com.livemart.backend.security;

import com.livemart.backend.model.UserToken;
import com.livemart.backend.repository.UserTokenRepository;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.Instant;
import java.util.Optional;

@Component @RequiredArgsConstructor
public class TokenAuthFilter implements Filter {

    private final UserTokenRepository tokens;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        // Expect "Authorization: Bearer <uuid>"
        String auth = req.getHeader("Authorization");
        if (auth != null && auth.startsWith("Bearer ")) {
            String token = auth.substring(7).trim();
            Optional<UserToken> ut = tokens.findByToken(token);
            if (ut.isPresent() && ut.get().getExpiresAt().isAfter(Instant.now())) {
                // For a full solution, attach a SecurityContext here with userId/roles.
                // For now, we just let it pass. You can map token→userId into a request attribute if desired.
                request.setAttribute("X-Auth-UserId", ut.get().getUserId());
            }
        }
        chain.doFilter(request, response);
    }
}

