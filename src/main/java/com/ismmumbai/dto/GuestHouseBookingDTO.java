package com.ismmumbai.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GuestHouseBookingDTO {
    private Long id;
    private String referenceCode;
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
    private String status;
    private String adminNotes;
    private LocalDateTime createdAt;
}
