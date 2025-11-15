package com.livemart.backend.service;

import com.livemart.backend.dto.PriceHistoryDto;
import com.livemart.backend.model.PriceHistory;
import com.livemart.backend.repository.PriceHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service @RequiredArgsConstructor
public class PriceHistoryService {
    private final PriceHistoryRepository repo;

    public List<PriceHistoryDto> get(String item, String vendor, Instant from, Instant to) {
        if (item == null || item.isBlank()) throw new IllegalArgumentException("item is required");
        Instant t2 = (to == null) ? Instant.now() : to;
        Instant t1 = (from == null) ? t2.minus(30, ChronoUnit.DAYS) : from;
        List<PriceHistory> rows = (vendor != null && !vendor.isBlank())
                ? repo.findByItemIgnoreCaseAndVendorIgnoreCaseAndTsBetweenOrderByTsAsc(item, vendor, t1, t2)
                : repo.findByItemIgnoreCaseAndTsBetweenOrderByTsAsc(item, t1, t2);
        return rows.stream().map(r -> new PriceHistoryDto(r.getTs(), r.getPrice(), r.getVendor(), r.getItem())).toList();
    }
}

