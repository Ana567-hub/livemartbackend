package com.livemart.backend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "addresses")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;  // link to User

    private String label;        // “Home”, “Office”, etc.
    private String line1;
    private String line2;
    private String city;
    private String state;
    private String pincode;

    private Double latitude;     // optional, for maps
    private Double longitude;    // optional
}