package com.ismmumbai.controller;

import com.ismmumbai.dto.CarouselImageDTO;
import com.ismmumbai.dto.CarouselImageRequest;
import com.ismmumbai.service.CarouselService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/carousel")
@RequiredArgsConstructor
public class AdminCarouselController {

    private final CarouselService carouselService;

    @GetMapping
    public List<CarouselImageDTO> getAll() {
        return carouselService.getAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CarouselImageDTO create(@RequestBody CarouselImageRequest req) {
        return carouselService.create(req);
    }

    @PutMapping("/{id}")
    public CarouselImageDTO update(@PathVariable Long id,
                                    @RequestBody CarouselImageRequest req) {
        return carouselService.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        carouselService.delete(id);
    }
}
