package com.ismmumbai.controller;

import com.ismmumbai.dto.CarouselImageDTO;
import com.ismmumbai.service.CarouselService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/carousel")
@RequiredArgsConstructor
public class CarouselController {

    private final CarouselService carouselService;

    @GetMapping
    public List<CarouselImageDTO> getAll() {
        return carouselService.getAll();
    }
}
