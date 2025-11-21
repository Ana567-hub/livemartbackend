package com.livemart.backend.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class OrderItemRequest {

    @JsonProperty("productId")
    @JsonAlias({"product_id"})
    @NotNull
    private Long productId;

    @JsonProperty("quantity")
    @JsonAlias({"qty"})
    @NotNull
    @Min(1)
    private Integer quantity;
}

