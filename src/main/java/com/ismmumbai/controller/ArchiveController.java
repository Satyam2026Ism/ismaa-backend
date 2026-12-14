package com.ismmumbai.controller;

import com.ismmumbai.dto.ArchiveImageDTO;
import com.ismmumbai.service.ArchiveService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/archives")
@RequiredArgsConstructor
public class ArchiveController {

    private final ArchiveService archiveService;

    @GetMapping
    public List<ArchiveImageDTO> getAll() {
        return archiveService.getAll();
    }
}
