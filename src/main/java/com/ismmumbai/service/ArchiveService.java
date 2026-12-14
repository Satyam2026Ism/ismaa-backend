package com.ismmumbai.service;

import com.ismmumbai.dto.ArchiveImageDTO;
import com.ismmumbai.dto.ArchiveImageRequest;
import com.ismmumbai.entity.ArchiveImage;
import com.ismmumbai.repository.ArchiveImageRepository;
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
public class ArchiveService {

    private final ArchiveImageRepository archiveImageRepository;

    public List<ArchiveImageDTO> getAll() {
        return archiveImageRepository.findAllByOrderByYearDesc()
                .stream().map(ArchiveService::toDTO).toList();
    }

    @Transactional
    public ArchiveImageDTO create(ArchiveImageRequest req) {
        ArchiveImage img = new ArchiveImage();
        img.setImageUrl(req.getImageUrl());
        img.setCaption(req.getCaption());
        img.setYear(req.getYear());
        img.setUploadedAt(LocalDateTime.now());
        return toDTO(archiveImageRepository.save(img));
    }

    @Transactional
    public ArchiveImageDTO update(Long id, ArchiveImageRequest req) {
        ArchiveImage img = archiveImageRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Archive image not found: " + id));
        img.setImageUrl(req.getImageUrl());
        img.setCaption(req.getCaption());
        img.setYear(req.getYear());
        return toDTO(archiveImageRepository.save(img));
    }

    @Transactional
    public void delete(Long id) {
        if (!archiveImageRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Archive image not found: " + id);
        }
        archiveImageRepository.deleteById(id);
    }

    private static ArchiveImageDTO toDTO(ArchiveImage e) {
        return ArchiveImageDTO.builder()
                .id(e.getId())
                .imageUrl(e.getImageUrl())
                .caption(e.getCaption())
                .year(e.getYear())
                .uploadedAt(e.getUploadedAt())
                .build();
    }
}
