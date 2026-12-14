package com.ismmumbai.controller;

import com.ismmumbai.dto.HotelInfoDTO;
import com.ismmumbai.service.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/hotel")
@RequiredArgsConstructor
public class HotelController {

    private final HotelService hotelService;

    @GetMapping
    public ResponseEntity<HotelInfoDTO> get() {
        HotelInfoDTO dto = hotelService.get();
        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }
}
