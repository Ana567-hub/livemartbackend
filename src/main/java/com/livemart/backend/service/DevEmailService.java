package com.livemart.backend.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class DevEmailService implements EmailService {
    @Override
    public void sendOtpEmail(String to, String code) {
        // Dev: log to console so you can copy code from logs
        log.info("Sending OTP to {} : code={}", to, code);
        // In prod: hook up JavaMailSender or any email provider
    }
}
