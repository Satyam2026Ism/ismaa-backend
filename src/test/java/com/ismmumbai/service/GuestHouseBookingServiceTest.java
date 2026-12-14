package com.ismmumbai.service;

import com.ismmumbai.dto.BookingStatusUpdateRequest;
import com.ismmumbai.dto.GuestHouseBookingDTO;
import com.ismmumbai.dto.GuestHouseBookingRequest;
import com.ismmumbai.entity.GuestHouseBooking;
import com.ismmumbai.repository.GuestHouseBookingRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GuestHouseBookingServiceTest {

    @Mock
    private GuestHouseBookingRepository repo;

    @Test
    void createBookingAssignsReferenceCodeAndComputesDays() {
        when(repo.save(any(GuestHouseBooking.class))).thenAnswer(inv -> {
            GuestHouseBooking b = inv.getArgument(0);
            if (b.getId() == null) b.setId(7L);
            return b;
        });

        LocalDate arrival = LocalDate.now().plusDays(5);
        LocalDate departure = arrival.plusDays(3);

        GuestHouseBookingRequest req = new GuestHouseBookingRequest();
        req.setMemberName("Sri Vijay Gupta");
        req.setEmail("vijay@example.com");
        req.setMobile("9833135753");
        req.setArrivalDate(arrival);
        req.setDepartureDate(departure);
        req.setBookingType("rooms");
        req.setRoomsCount(1);
        req.setEstimatedAmount(4500);

        GuestHouseBookingService svc = new GuestHouseBookingService(repo);
        GuestHouseBookingDTO dto = svc.create(req);

        assertEquals(3, dto.getTotalDays());
        assertEquals("PENDING", dto.getStatus());
        assertNotNull(dto.getReferenceCode());
        assertTrue(dto.getReferenceCode().endsWith("-0007"));
    }

    @Test
    void rejectInvalidEmailMobileOrPastArrivalDate() {
        GuestHouseBookingService svc = new GuestHouseBookingService(repo);
        LocalDate arrival = LocalDate.now().plusDays(2);

        GuestHouseBookingRequest badEmail = new GuestHouseBookingRequest();
        badEmail.setMemberName("Vijay Gupta");
        badEmail.setEmail("njnfjk");
        badEmail.setMobile("9833135753");
        badEmail.setArrivalDate(arrival);
        badEmail.setDepartureDate(arrival.plusDays(1));
        assertThrows(ResponseStatusException.class, () -> svc.create(badEmail));

        GuestHouseBookingRequest badMobile = new GuestHouseBookingRequest();
        badMobile.setMemberName("Vijay Gupta");
        badMobile.setEmail("vijay@example.com");
        badMobile.setMobile("nfsjsnn");
        badMobile.setArrivalDate(arrival);
        badMobile.setDepartureDate(arrival.plusDays(1));
        assertThrows(ResponseStatusException.class, () -> svc.create(badMobile));

        GuestHouseBookingRequest pastDate = new GuestHouseBookingRequest();
        pastDate.setMemberName("Vijay Gupta");
        pastDate.setEmail("vijay@example.com");
        pastDate.setMobile("9833135753");
        pastDate.setArrivalDate(LocalDate.now().minusDays(1));
        pastDate.setDepartureDate(arrival);
        assertThrows(ResponseStatusException.class, () -> svc.create(pastDate));
    }

    @Test
    void rejectInvalidStatusUpdate() {
        GuestHouseBooking existing = new GuestHouseBooking();
        existing.setId(1L);
        existing.setStatus("PENDING");
        when(repo.findById(1L)).thenReturn(Optional.of(existing));

        BookingStatusUpdateRequest upd = new BookingStatusUpdateRequest();
        upd.setStatus("INVALID_STATE");

        GuestHouseBookingService svc = new GuestHouseBookingService(repo);
        assertThrows(ResponseStatusException.class, () -> svc.updateStatus(1L, upd));
    }
}
