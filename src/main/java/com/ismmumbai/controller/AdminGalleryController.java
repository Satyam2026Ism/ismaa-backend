package com.ismmumbai.controller;

import com.ismmumbai.dto.GalleryImageDTO;
import com.ismmumbai.dto.GalleryImageRequest;
import com.ismmumbai.service.GalleryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/gallery")
@RequiredArgsConstructor
public class AdminGalleryController {

    private final GalleryService galleryService;

    @GetMapping
    public List<GalleryImageDTO> getAll() {
        return galleryService.getAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GalleryImageDTO create(@RequestBody GalleryImageRequest req) {
        return galleryService.create(req);
    }

    @PutMapping("/{id}")
    public GalleryImageDTO update(@PathVariable Long id, @RequestBody GalleryImageRequest req) {
        return galleryService.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        galleryService.delete(id);
    }
}
