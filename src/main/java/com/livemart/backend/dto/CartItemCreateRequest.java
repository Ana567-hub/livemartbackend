package com.livemart.backend.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class CartItemCreateRequest {

    @NotNull
    @JsonAlias({"product_id","productId"})
    private Long productId;

    @NotNull @Min(1)
    private Integer qty;
}


