package com.livemart.backend.service;

public interface EmailService {
    void sendOtpEmail(String to, String code);
}
