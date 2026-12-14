package com.ismmumbai.controller;

import com.ismmumbai.dto.GalleryImageDTO;
import com.ismmumbai.service.GalleryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/gallery")
@RequiredArgsConstructor
public class GalleryController {

    private final GalleryService galleryService;

    @GetMapping
    public List<GalleryImageDTO> getAll() {
        return galleryService.getAll();
    }
}
