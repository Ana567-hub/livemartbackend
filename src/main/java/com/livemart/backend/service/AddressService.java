package com.livemart.backend.service;

import com.livemart.backend.dto.address.AddressCreateRequest;
import com.livemart.backend.dto.address.AddressDto;
import com.livemart.backend.dto.address.AddressUpdateRequest;
import com.livemart.backend.model.Address;
import com.livemart.backend.repository.AddressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository repo;

    private AddressDto toDto(Address a) {
        return AddressDto.builder()
                .id(a.getId())
                .label(a.getLabel())
                .line1(a.getLine1())
                .line2(a.getLine2())
                .city(a.getCity())
                .state(a.getState())
                .pincode(a.getPincode())
                .latitude(a.getLatitude())
                .longitude(a.getLongitude())
                .build();
    }

    public List<AddressDto> list(Long userId) {
        return repo.findByUserId(userId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public AddressDto create(Long userId, AddressCreateRequest req) {
        Address a = Address.builder()
                .userId(userId)
                .label(req.getLabel())
                .line1(req.getLine1())
                .line2(req.getLine2())
                .city(req.getCity())
                .state(req.getState())
                .pincode(req.getPincode())
                .latitude(req.getLatitude())
                .longitude(req.getLongitude())
                .build();

        return toDto(repo.save(a));
    }

    public AddressDto update(Long userId, Long id, AddressUpdateRequest req) {
        Address a = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("address not found"));

        if (!a.getUserId().equals(userId)) {
            throw new IllegalArgumentException("not your address");
        }

        if (req.getLabel() != null) a.setLabel(req.getLabel());
        if (req.getLine1() != null) a.setLine1(req.getLine1());
        if (req.getLine2() != null) a.setLine2(req.getLine2());
        if (req.getCity() != null) a.setCity(req.getCity());
        if (req.getState() != null) a.setState(req.getState());
        if (req.getPincode() != null) a.setPincode(req.getPincode());
        if (req.getLatitude() != null) a.setLatitude(req.getLatitude());
        if (req.getLongitude() != null) a.setLongitude(req.getLongitude());

        return toDto(repo.save(a));
    }

    public void delete(Long userId, Long id) {
        Address a = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("address not found"));

        if (!a.getUserId().equals(userId)) {
            throw new IllegalArgumentException("not your address");
        }

        repo.delete(a);
    }
}
