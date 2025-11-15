package com.livemart.backend.dto;
import lombok.*; import java.time.Instant;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PriceHistoryDto { private Instant ts; private Double price; private String vendor; private String item; }

