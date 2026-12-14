package com.ismmumbai.controller;

import com.ismmumbai.dto.GuestHouseBookingDTO;
import com.ismmumbai.dto.GuestHouseBookingRequest;
import com.ismmumbai.service.GuestHouseBookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/guest-house/bookings")
@RequiredArgsConstructor
public class GuestHouseBookingController {

    private final GuestHouseBookingService bookingService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GuestHouseBookingDTO submit(@RequestBody GuestHouseBookingRequest req) {
        return bookingService.create(req);
    }
}
