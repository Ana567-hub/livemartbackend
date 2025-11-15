package com.livemart.backend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "vendors")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Vendor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String vendor;      // display name

    @Column(nullable=false)
    private String region;      // e.g. "Hyderabad"

    private Double rating;      // 0-5
    @Column(length=1000)
    private String story;       // short blurb
}

