package com.livemart.backend.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class CartItemUpdateRequest {
    @NotNull       // must be present
    @Min(0)        // allow 0 to mean "remove", or change to @Min(1) if you prefer
    private Integer qty;
}

