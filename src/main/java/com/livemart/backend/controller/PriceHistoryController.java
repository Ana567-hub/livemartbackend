package com.livemart.backend.controller;

import com.livemart.backend.dto.PriceHistoryDto;
import com.livemart.backend.service.PriceHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1")   // <-- base path
@RequiredArgsConstructor
public class PriceHistoryController {

    private final PriceHistoryService service;

    @GetMapping("/price-history")   // <-- full path = /api/v1/price-history
    public List<PriceHistoryDto> history(
            @RequestParam String item,
            @RequestParam(required=false) String vendor,
            @RequestParam(required=false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant from,
            @RequestParam(required=false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant to) {
        return service.get(item, vendor, from, to);
    }
}


