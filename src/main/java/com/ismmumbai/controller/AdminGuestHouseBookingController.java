package com.ismmumbai.controller;

import com.ismmumbai.dto.BookingStatusUpdateRequest;
import com.ismmumbai.dto.GuestHouseBookingDTO;
import com.ismmumbai.service.GuestHouseBookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/bookings")
@RequiredArgsConstructor
public class AdminGuestHouseBookingController {

    private final GuestHouseBookingService bookingService;

    @GetMapping
    public List<GuestHouseBookingDTO> getAll() {
        return bookingService.getAll();
    }

    @PutMapping("/{id}")
    public GuestHouseBookingDTO updateStatus(@PathVariable Long id,
                                             @RequestBody BookingStatusUpdateRequest req) {
        return bookingService.updateStatus(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        bookingService.delete(id);
    }
}
