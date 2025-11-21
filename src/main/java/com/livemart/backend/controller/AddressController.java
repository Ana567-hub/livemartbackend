package com.livemart.backend.controller;

import com.livemart.backend.dto.address.AddressCreateRequest;
import com.livemart.backend.dto.address.AddressDto;
import com.livemart.backend.dto.address.AddressUpdateRequest;
import com.livemart.backend.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService service;

    private Long userIdFromHeader(String header) {
        if (header == null || header.isBlank()) return 1L;
        return Long.parseLong(header);
    }

    // GET all addresses for current user
    @GetMapping("/users/addresses")
    public List<AddressDto> list(
            @RequestHeader(value = "X-User-Id", required = false) String userHeader
    ) {
        return service.list(userIdFromHeader(userHeader));
    }

    // ADD new address
    @PostMapping("/users/addresses")
    public AddressDto create(
            @RequestHeader(value = "X-User-Id", required = false) String userHeader,
            @RequestBody AddressCreateRequest req
    ) {
        return service.create(userIdFromHeader(userHeader), req);
    }

    // UPDATE existing address
    @PutMapping("/users/addresses/{id}")
    public AddressDto update(
            @RequestHeader(value = "X-User-Id", required = false) String userHeader,
            @PathVariable Long id,
            @RequestBody AddressUpdateRequest req
    ) {
        return service.update(userIdFromHeader(userHeader), id, req);
    }

    // DELETE address
    @DeleteMapping("/users/addresses/{id}")
    public void delete(
            @RequestHeader(value = "X-User-Id", required = false) String userHeader,
            @PathVariable Long id
    ) {
        service.delete(userIdFromHeader(userHeader), id);
    }
}
