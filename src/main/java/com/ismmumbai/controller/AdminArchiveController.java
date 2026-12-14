package com.ismmumbai.controller;

import com.ismmumbai.dto.ArchiveImageDTO;
import com.ismmumbai.dto.ArchiveImageRequest;
import com.ismmumbai.service.ArchiveService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/archives")
@RequiredArgsConstructor
public class AdminArchiveController {

    private final ArchiveService archiveService;

    @GetMapping
    public List<ArchiveImageDTO> getAll() {
        return archiveService.getAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ArchiveImageDTO create(@RequestBody ArchiveImageRequest req) {
        return archiveService.create(req);
    }

    @PutMapping("/{id}")
    public ArchiveImageDTO update(@PathVariable Long id, @RequestBody ArchiveImageRequest req) {
        return archiveService.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        archiveService.delete(id);
    }
}
