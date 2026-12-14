package com.ismmumbai.controller;

import com.ismmumbai.dto.ChapterDTO;
import com.ismmumbai.dto.ChapterRequest;
import com.ismmumbai.service.ChapterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/chapters")
@RequiredArgsConstructor
public class AdminChapterController {

    private final ChapterService chapterService;

    @GetMapping
    public List<ChapterDTO> getAll() {
        return chapterService.getAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ChapterDTO create(@RequestBody ChapterRequest req) {
        return chapterService.create(req);
    }

    @PutMapping("/{id}")
    public ChapterDTO update(@PathVariable Long id, @RequestBody ChapterRequest req) {
        return chapterService.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        chapterService.delete(id);
    }
}
