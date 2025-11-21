package com.livemart.backend.controller;

import com.livemart.backend.model.Vendor;
import com.livemart.backend.repository.VendorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Simple shops/nearby endpoint that returns vendors by region query.
 * If lat/lng provided we try to map to a region (very naive).
 */
@RestController
@RequestMapping("/api/v1/shops")
@RequiredArgsConstructor
public class ShopController {

    private final VendorRepository vendors;

    @GetMapping("/nearby")
    public ResponseEntity<List<Vendor>> nearby(
            @RequestParam(required = false) Double lat,
            @RequestParam(required = false) Double lng,
            @RequestParam(required = false) Integer distance,
            @RequestParam(required = false) String region
    ) {
        // If region explicitly provided, use it
        if (region != null && !region.isBlank()) {
            return ResponseEntity.ok(vendors.findByRegionIgnoreCase(region));
        }

        // very naive lat/lng -> region mapping
        if (lat != null && lng != null) {
            String mapped = mapLatLngToRegion(lat, lng);
            return ResponseEntity.ok(vendors.findByRegionIgnoreCase(mapped));
        }

        // default: return all vendors
        return ResponseEntity.ok(vendors.findAll());
    }

    private String mapLatLngToRegion(double lat, double lng) {
        // extremely naive mapping — adjust if you have coordinates
        if (lat > 13 && lat < 18) return "Hyderabad";
        if (lat >= 12 && lat <= 13.5) return "Bangalore";
        if (lat >= 9 && lat <= 11) return "Kochi";
        return "Hyderabad";
    }
}
