package com.livemart.backend.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class OrderCreateRequest {

    @NotNull
    private Long deliveryAddressId;

    // Accept date only "yyyy-MM-dd" — will convert in service
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate deliveryDate;

    private String paymentMethod;
    private Boolean isOffline = false;

    @Valid
    private List<OrderItemRequest> items; // optional — if absent, create from cart
}


