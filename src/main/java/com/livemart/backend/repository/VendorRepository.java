package com.livemart.backend.repository;

import com.livemart.backend.model.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VendorRepository extends JpaRepository<Vendor, Long> {
    List<Vendor> findByRegionIgnoreCase(String region);
}

