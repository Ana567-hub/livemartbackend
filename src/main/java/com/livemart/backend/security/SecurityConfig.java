package com.livemart.backend.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/**").permitAll()   // 👈 TEMP: open everything
                )
                .headers(h -> h.frameOptions(f -> f.sameOrigin())) // for H2 console
                .httpBasic(Customizer.withDefaults());

        // IMPORTANT: remove/disable any JWT config for now.
        // No: http.oauth2ResourceServer(oauth -> oauth.jwt(...));
        // No custom JwtAuthFilter.
        return http.build();
    }
}



