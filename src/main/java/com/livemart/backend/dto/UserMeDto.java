package com.livemart.backend.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserMeDto {
    private Long id;
    private String name;
    private String email;
    private String region;
    private Integer loyalty_points;
}

