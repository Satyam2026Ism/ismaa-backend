package com.ismmumbai.service;

import com.ismmumbai.dto.ChapterDTO;
import com.ismmumbai.dto.ChapterRequest;
import com.ismmumbai.entity.Chapter;
import com.ismmumbai.repository.ChapterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ChapterService {

    private final ChapterRepository chapterRepository;

    public List<ChapterDTO> getAll() {
        return chapterRepository.findAllByOrderByDisplayOrderAsc()
                .stream().map(ChapterService::toDTO).toList();
    }

    @Transactional
    public ChapterDTO create(ChapterRequest req) {
        validateChapter(req);
        Chapter c = new Chapter();
        apply(c, req);
        return toDTO(chapterRepository.save(c));
    }

    @Transactional
    public ChapterDTO update(Long id, ChapterRequest req) {
        validateChapter(req);
        Chapter c = findOrThrow(id);
        apply(c, req);
        return toDTO(chapterRepository.save(c));
    }

    private static void validateChapter(ChapterRequest req) {
        if (req == null || !StringUtils.hasText(req.getName())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Chapter name is required.");
        }
        if (StringUtils.hasText(req.getEmail())
                && !req.getEmail().trim().matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid chapter email address.");
        }
        if (StringUtils.hasText(req.getWebsite())
                && !req.getWebsite().trim().matches("^(?i)https?://.+")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Website URL must start with http:// or https://.");
        }
    }

    @Transactional
    public void delete(Long id) {
        findOrThrow(id);
        chapterRepository.deleteById(id);
    }

    private Chapter findOrThrow(Long id) {
        return chapterRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Chapter not found: " + id));
    }

    private static void apply(Chapter c, ChapterRequest req) {
        c.setName(req.getName());
        c.setAddress(req.getAddress());
        c.setWebsite(req.getWebsite());
        c.setEmail(req.getEmail());
        c.setContactNo(req.getContactNo());
        c.setPhotoUrl(req.getPhotoUrl());
        c.setDisplayOrder(req.getDisplayOrder());
    }

    private static ChapterDTO toDTO(Chapter e) {
        return ChapterDTO.builder()
                .id(e.getId())
                .name(e.getName())
                .address(e.getAddress())
                .website(e.getWebsite())
                .email(e.getEmail())
                .contactNo(e.getContactNo())
                .photoUrl(e.getPhotoUrl())
                .displayOrder(e.getDisplayOrder())
                .build();
    }
}
