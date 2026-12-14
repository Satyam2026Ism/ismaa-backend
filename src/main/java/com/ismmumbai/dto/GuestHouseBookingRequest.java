package com.ismmumbai.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class GuestHouseBookingRequest {
    private String memberName;
    private String lmNo;
    private String batch;
    private String discipline;
    private String email;
    private String mobile;
    private Integer personsCount;
    private String category;
    private Boolean isSponsored;
    private String guestName;
    private String guestMobile;
    private Integer totalGuests;
    private String bookingType;
    private Integer roomsCount;
    private LocalDate arrivalDate;
    private LocalDate departureDate;
    private Integer totalDays;
    private Integer estimatedAmount;
}
