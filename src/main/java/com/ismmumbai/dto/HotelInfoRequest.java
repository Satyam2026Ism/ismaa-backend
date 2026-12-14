package com.ismmumbai.dto;

import lombok.Data;

@Data
public class HotelInfoRequest {
    private String name;
    private String description;
    private String address;
    private String contact;
    private String email;
    private String bookingLink;
    private String amenities;
}
