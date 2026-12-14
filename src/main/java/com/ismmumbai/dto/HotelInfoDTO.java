package com.ismmumbai.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HotelInfoDTO {
    private Long id;
    private String name;
    private String description;
    private String address;
    private String contact;
    private String email;
    private String bookingLink;
    private String amenities;
}
