package com.ismmumbai.controller;

import com.ismmumbai.dto.HotelInfoDTO;
import com.ismmumbai.dto.HotelInfoRequest;
import com.ismmumbai.service.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/hotel")
@RequiredArgsConstructor
public class AdminHotelController {

    private final HotelService hotelService;

    @GetMapping
    public ResponseEntity<HotelInfoDTO> get() {
        HotelInfoDTO dto = hotelService.get();
        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public HotelInfoDTO saveOrUpdate(@RequestBody HotelInfoRequest req) {
        return hotelService.saveOrUpdate(req);
    }

    @PutMapping("/{id}")
    public HotelInfoDTO update(@PathVariable Long id,
                               @RequestBody HotelInfoRequest req) {
        return hotelService.update(id, req);
    }
}
