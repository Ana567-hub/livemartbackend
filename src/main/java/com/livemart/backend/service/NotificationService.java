package com.livemart.backend.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class NotificationService {
    public void send(String to, String subject, String body) {
        // console-based notification. Replace with real email later.
        log.info("Sending email to {}: {} - {}", to, subject, body);
        // also print to stdout for clarity
        System.out.println("Sending email to " + to + ": " + subject + " - " + body);
    }
}
