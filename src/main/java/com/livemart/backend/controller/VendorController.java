package com.livemart.backend.controller;

import com.livemart.backend.dto.common.VendorDto;
import com.livemart.backend.service.VendorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class VendorController {
    private final VendorService service;

    @GetMapping("/vendors")
    public List<VendorDto> list(@RequestParam(required = false) String region) {
        return service.list(region);
    }

    // <-- add this
    @GetMapping("/vendors/{id}")
    public VendorDto getById(@PathVariable("id") Long id) {
        return service.getById(id);
    }

}


