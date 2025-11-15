package com.livemart.backend.dto.common;


import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class VendorDto {
    private Long id;
    private String vendor;
    private String region;
    private Double rating;
    private String story;
}

