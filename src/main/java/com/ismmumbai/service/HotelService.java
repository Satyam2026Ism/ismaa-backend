package com.ismmumbai.service;

import com.ismmumbai.dto.HotelInfoDTO;
import com.ismmumbai.dto.HotelInfoRequest;
import com.ismmumbai.entity.HotelInfo;
import com.ismmumbai.repository.HotelInfoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ResponseStatusException;

import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class HotelService {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]{2,}$");
    private static final Pattern BOOKING_LINK_PATTERN =
            Pattern.compile("^(?:#[^\\s]*|https?://[^\\s]+)$", Pattern.CASE_INSENSITIVE);

    private final HotelInfoRepository hotelInfoRepository;

    public HotelInfoDTO get() {
        return hotelInfoRepository.findAll().stream()
                .findFirst()
                .map(HotelService::toDTO)
                .orElse(null);
    }

    @Transactional
    public HotelInfoDTO saveOrUpdate(HotelInfoRequest req) {
        validateHotelRequest(req);
        HotelInfo h = hotelInfoRepository.findAll().stream()
                .findFirst()
                .orElseGet(HotelInfo::new);
        apply(h, req);
        return toDTO(hotelInfoRepository.save(h));
    }

    @Transactional
    public HotelInfoDTO update(Long id, HotelInfoRequest req) {
        validateHotelRequest(req);
        HotelInfo h = hotelInfoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Hotel info not found: " + id));
        apply(h, req);
        return toDTO(hotelInfoRepository.save(h));
    }

    private static void validateHotelRequest(HotelInfoRequest req) {
        if (req == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Guest House details are required.");
        }
        if (!StringUtils.hasText(req.getName()) || req.getName().trim().length() < 2) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Please enter a valid Guest House name.");
        }
        if (StringUtils.hasText(req.getEmail()) && !EMAIL_PATTERN.matcher(req.getEmail().trim()).matches()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Please enter a valid contact email address.");
        }
        if (StringUtils.hasText(req.getBookingLink())
                && !BOOKING_LINK_PATTERN.matcher(req.getBookingLink().trim()).matches()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Booking link must be an anchor (#...) or start with http:// or https://.");
        }
    }

    private static void apply(HotelInfo h, HotelInfoRequest req) {
        h.setName(req.getName());
        h.setDescription(req.getDescription());
        h.setAddress(req.getAddress());
        h.setContact(req.getContact());
        h.setEmail(req.getEmail());
        h.setBookingLink(req.getBookingLink());
        h.setAmenities(req.getAmenities());
    }

    private static HotelInfoDTO toDTO(HotelInfo e) {
        return HotelInfoDTO.builder()
                .id(e.getId())
                .name(e.getName())
                .description(e.getDescription())
                .address(e.getAddress())
                .contact(e.getContact())
                .email(e.getEmail())
                .bookingLink(e.getBookingLink())
                .amenities(e.getAmenities())
                .build();
    }
}
