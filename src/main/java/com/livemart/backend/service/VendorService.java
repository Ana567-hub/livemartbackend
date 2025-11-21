package com.livemart.backend.service;

import com.livemart.backend.dto.common.VendorDto;

import java.util.List;

public interface VendorService {

    List<VendorDto> list(String region);

    VendorDto getById(Long id);
}
