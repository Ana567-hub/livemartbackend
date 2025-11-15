package com.livemart.backend.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OrderCreateRequest {
    @NotNull @JsonAlias({"address_id","addressId"})
    private Long addressId;

    @NotNull @JsonAlias({"payment_method","paymentMethod"})
    private String paymentMethod;     // card|upi|cod

    @JsonAlias({"is_offline","isOffline"})
    private Boolean isOffline;        // default false if null
}

