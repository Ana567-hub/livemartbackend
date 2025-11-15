package com.livemart.backend.service;

import com.livemart.backend.dto.common.VendorDto;
import com.livemart.backend.model.Vendor;
import com.livemart.backend.repository.VendorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service @RequiredArgsConstructor
public class VendorService {
    private final VendorRepository repo;

    public List<VendorDto> list(String region) {
        List<Vendor> vendors = (region == null || region.isBlank())
                ? repo.findAll()
                : repo.findByRegionIgnoreCase(region);
        return vendors.stream().map(this::toDto).toList();
    }

    private VendorDto toDto(Vendor v) {
        return VendorDto.builder()
                .id(v.getId()).vendor(v.getVendor()).region(v.getRegion())
                .rating(v.getRating()).story(v.getStory()).build();
    }
}

