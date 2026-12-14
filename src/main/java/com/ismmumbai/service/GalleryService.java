package com.ismmumbai.service;

import com.ismmumbai.dto.GalleryImageDTO;
import com.ismmumbai.dto.GalleryImageRequest;
import com.ismmumbai.entity.GalleryImage;
import com.ismmumbai.repository.GalleryImageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GalleryService {

    private final GalleryImageRepository galleryImageRepository;

    public List<GalleryImageDTO> getAll() {
        return galleryImageRepository.findAllByOrderByUploadedAtDesc()
                .stream().map(GalleryService::toDTO).toList();
    }

    @Transactional
    public GalleryImageDTO create(GalleryImageRequest req) {
        GalleryImage img = new GalleryImage();
        img.setImageUrl(req.getImageUrl());
        img.setCaption(req.getCaption());
        img.setUploadedAt(LocalDateTime.now());
        return toDTO(galleryImageRepository.save(img));
    }

    @Transactional
    public GalleryImageDTO update(Long id, GalleryImageRequest req) {
        GalleryImage img = galleryImageRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Gallery image not found: " + id));
        img.setImageUrl(req.getImageUrl());
        img.setCaption(req.getCaption());
        return toDTO(galleryImageRepository.save(img));
    }

    @Transactional
    public void delete(Long id) {
        if (!galleryImageRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Gallery image not found: " + id);
        }
        galleryImageRepository.deleteById(id);
    }

    private static GalleryImageDTO toDTO(GalleryImage e) {
        return GalleryImageDTO.builder()
                .id(e.getId())
                .imageUrl(e.getImageUrl())
                .caption(e.getCaption())
                .uploadedAt(e.getUploadedAt())
                .build();
    }
}
