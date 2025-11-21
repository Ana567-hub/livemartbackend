package com.livemart.backend.service.impl;

import com.livemart.backend.dto.FeedbackRequest;
import com.livemart.backend.dto.FeedbackResponse;
import com.livemart.backend.dto.FeedbackResponse;
import com.livemart.backend.model.Feedback;
import com.livemart.backend.repository.FeedbackRepository;
import com.livemart.backend.service.FeedbackService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FeedbackServiceImpl implements FeedbackService {
    private final FeedbackRepository repo;

    @Override
    public FeedbackResponse create(Long userId, FeedbackRequest req) {
        Feedback f = Feedback.builder()
                .productId(req.getProductId())
                .userId(userId)
                .rating(req.getRating())
                .comment(req.getComment())
                .createdAt(Instant.now())
                .build();
        f = repo.save(f);
        return toDto(f);
    }

    @Override
    public List<FeedbackResponse> listForProduct(Long productId) {
        return repo.findByProductIdOrderByCreatedAtDesc(productId)
                .stream().map(this::toDto).toList();
    }

    private FeedbackResponse toDto(Feedback f) {
        return FeedbackResponse.builder()
                .id(f.getId())
                .productId(f.getProductId())
                .userId(f.getUserId())
                .rating(f.getRating())
                .comment(f.getComment())
                .createdAt(f.getCreatedAt())
                .build();
    }
}

