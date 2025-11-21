package com.livemart.backend.service;

import com.livemart.backend.dto.FeedbackRequest;
import com.livemart.backend.dto.FeedbackResponse;

import java.util.List;

public interface FeedbackService {
    FeedbackResponse create(Long userId, FeedbackRequest req);
    List<FeedbackResponse> listForProduct(Long productId);
}

