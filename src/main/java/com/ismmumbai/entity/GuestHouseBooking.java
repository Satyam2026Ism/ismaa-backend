package com.ismmumbai.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "guest_house_bookings")
public class GuestHouseBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "reference_code", unique = true)
    private String referenceCode;

    @Column(name = "member_name", nullable = false)
    private String memberName;

    @Column(name = "lm_no")
    private String lmNo;

    private String batch;

    private String discipline;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String mobile;

    @Column(name = "persons_count")
    private Integer personsCount;

    private String category;

    @Column(name = "is_sponsored", nullable = false)
    private Boolean isSponsored = false;

    @Column(name = "guest_name")
    private String guestName;

    @Column(name = "guest_mobile")
    private String guestMobile;

    @Column(name = "total_guests")
    private Integer totalGuests;

    @Column(name = "booking_type")
    private String bookingType;

    @Column(name = "rooms_count")
    private Integer roomsCount;

    @Column(name = "arrival_date")
    private LocalDate arrivalDate;

    @Column(name = "departure_date")
    private LocalDate departureDate;

    @Column(name = "total_days")
    private Integer totalDays;

    @Column(name = "estimated_amount")
    private Integer estimatedAmount;

    @Column(nullable = false)
    private String status = "PENDING";

    @Column(name = "admin_notes", columnDefinition = "TEXT")
    private String adminNotes;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}
