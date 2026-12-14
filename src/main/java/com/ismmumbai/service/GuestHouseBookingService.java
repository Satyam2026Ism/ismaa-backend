package com.ismmumbai.service;

import com.ismmumbai.dto.BookingStatusUpdateRequest;
import com.ismmumbai.dto.GuestHouseBookingDTO;
import com.ismmumbai.dto.GuestHouseBookingRequest;
import com.ismmumbai.entity.GuestHouseBooking;
import com.ismmumbai.repository.GuestHouseBookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Year;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GuestHouseBookingService {

    private static final Set<String> ALLOWED_STATUSES = Set.of(
            "PENDING", "PROVISIONALLY_ALLOTTED", "CONFIRMED", "CANCELLED", "REJECTED"
    );
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern NAME_PATTERN =
            Pattern.compile("^[A-Za-z][A-Za-z.\\s'()-]{1,119}$");

    private final GuestHouseBookingRepository bookingRepository;

    public List<GuestHouseBookingDTO> getAll() {
        return bookingRepository.findAllByOrderByCreatedAtDesc()
                .stream().map(GuestHouseBookingService::toDTO).toList();
    }

    @Transactional
    public GuestHouseBookingDTO create(GuestHouseBookingRequest req) {
        String memberName = req.getMemberName() != null ? req.getMemberName().trim() : "";
        String email = req.getEmail() != null ? req.getEmail().trim() : "";
        String mobile = req.getMobile() != null ? req.getMobile().trim() : "";

        if (!NAME_PATTERN.matcher(memberName).matches()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Please enter a valid alumni member name (letters, spaces, dots, hyphens, min 2 characters).");
        }
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Please enter a valid email address.");
        }
        if (!isValidPhone(mobile)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Please enter a valid 10 to 15 digit mobile number without letters.");
        }
        if (StringUtils.hasText(req.getBatch())) {
            String batchStr = req.getBatch().trim();
            if (!batchStr.matches("\\d{4}")) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Batch must be a 4-digit year.");
            }
            int yr = Integer.parseInt(batchStr);
            if (yr < 1926 || yr > Year.now().getValue() + 5) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Batch year is out of valid range.");
            }
        }
        if (req.getArrivalDate() == null || req.getDepartureDate() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Arrival and departure dates are required.");
        }
        if (req.getArrivalDate().isBefore(LocalDate.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Arrival date cannot be in the past.");
        }
        if (!req.getDepartureDate().isAfter(req.getArrivalDate())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Departure date must be after arrival date.");
        }
        if (Boolean.TRUE.equals(req.getIsSponsored())) {
            String guestName = req.getGuestName() != null ? req.getGuestName().trim() : "";
            String guestMobile = req.getGuestMobile() != null ? req.getGuestMobile().trim() : "";
            if (!NAME_PATTERN.matcher(guestName).matches()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Please enter a valid sponsored guest name.");
            }
            if (!isValidPhone(guestMobile)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Please enter a valid mobile number for the sponsored guest.");
            }
        }

        int persons = req.getPersonsCount() != null ? req.getPersonsCount() : 1;
        if (persons < 1 || persons > 10) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Number of persons must be between 1 and 10.");
        }

        GuestHouseBooking b = new GuestHouseBooking();
        b.setMemberName(memberName);
        b.setLmNo(StringUtils.hasText(req.getLmNo()) ? req.getLmNo().trim() : null);
        b.setBatch(StringUtils.hasText(req.getBatch()) ? req.getBatch().trim() : null);
        b.setDiscipline(StringUtils.hasText(req.getDiscipline()) ? req.getDiscipline().trim() : null);
        b.setEmail(email);
        b.setMobile(mobile);
        b.setPersonsCount(persons);
        b.setCategory(StringUtils.hasText(req.getCategory()) ? req.getCategory().trim() : "life");
        b.setIsSponsored(Boolean.TRUE.equals(req.getIsSponsored()));
        b.setGuestName(StringUtils.hasText(req.getGuestName()) ? req.getGuestName().trim() : null);
        b.setGuestMobile(StringUtils.hasText(req.getGuestMobile()) ? req.getGuestMobile().trim() : null);
        b.setTotalGuests(req.getTotalGuests());
        b.setBookingType(StringUtils.hasText(req.getBookingType()) ? req.getBookingType().trim() : "rooms");
        b.setRoomsCount(req.getRoomsCount());
        b.setArrivalDate(req.getArrivalDate());
        b.setDepartureDate(req.getDepartureDate());

        int days = (int) ChronoUnit.DAYS.between(req.getArrivalDate(), req.getDepartureDate());
        b.setTotalDays(days > 0 ? days : 1);
        b.setEstimatedAmount(req.getEstimatedAmount());
        b.setStatus("PENDING");
        b.setCreatedAt(LocalDateTime.now());

        GuestHouseBooking saved = bookingRepository.save(b);
        saved.setReferenceCode(String.format("ISMAA-GH-%d-%04d", Year.now().getValue(), saved.getId()));
        return toDTO(bookingRepository.save(saved));
    }

    @Transactional
    public GuestHouseBookingDTO updateStatus(Long id, BookingStatusUpdateRequest req) {
        GuestHouseBooking b = bookingRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking not found: " + id));
        if (StringUtils.hasText(req.getStatus())) {
            String next = req.getStatus().trim().toUpperCase();
            if (!ALLOWED_STATUSES.contains(next)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid status: " + next);
            }
            b.setStatus(next);
        }
        b.setAdminNotes(req.getAdminNotes());
        return toDTO(bookingRepository.save(b));
    }

    @Transactional
    public void delete(Long id) {
        if (!bookingRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking not found: " + id);
        }
        bookingRepository.deleteById(id);
    }

    private static boolean isValidPhone(String raw) {
        if (!StringUtils.hasText(raw) || raw.matches(".*[a-zA-Z].*")) {
            return false;
        }
        String digits = raw.replaceAll("[\\s\\-().+]", "");
        return digits.matches("\\d{10,15}");
    }

    private static GuestHouseBookingDTO toDTO(GuestHouseBooking b) {
        return GuestHouseBookingDTO.builder()
                .id(b.getId())
                .referenceCode(b.getReferenceCode())
                .memberName(b.getMemberName())
                .lmNo(b.getLmNo())
                .batch(b.getBatch())
                .discipline(b.getDiscipline())
                .email(b.getEmail())
                .mobile(b.getMobile())
                .personsCount(b.getPersonsCount())
                .category(b.getCategory())
                .isSponsored(b.getIsSponsored())
                .guestName(b.getGuestName())
                .guestMobile(b.getGuestMobile())
                .totalGuests(b.getTotalGuests())
                .bookingType(b.getBookingType())
                .roomsCount(b.getRoomsCount())
                .arrivalDate(b.getArrivalDate())
                .departureDate(b.getDepartureDate())
                .totalDays(b.getTotalDays())
                .estimatedAmount(b.getEstimatedAmount())
                .status(b.getStatus())
                .adminNotes(b.getAdminNotes())
                .createdAt(b.getCreatedAt())
                .build();
    }
}
