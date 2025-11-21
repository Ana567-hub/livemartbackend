package com.livemart.backend.dto.address;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class AddressUpdateRequest {
    private String label;
    private String line1;
    private String line2;
    private String city;
    private String state;
    private String pincode;
    private Double latitude;
    private Double longitude;
}
