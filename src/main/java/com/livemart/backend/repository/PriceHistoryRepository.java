package com.livemart.backend.repository;

import com.livemart.backend.model.PriceHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface PriceHistoryRepository extends JpaRepository<PriceHistory, Long> {
    List<PriceHistory> findByItemIgnoreCaseAndVendorIgnoreCaseAndTsBetweenOrderByTsAsc(
            String item, String vendor, Instant from, Instant to);
    List<PriceHistory> findByItemIgnoreCaseAndTsBetweenOrderByTsAsc(
            String item, Instant from, Instant to);
}

