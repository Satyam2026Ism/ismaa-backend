package com.ismmumbai.controller;

import com.ismmumbai.dto.ChapterDTO;
import com.ismmumbai.service.ChapterService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/chapters")
@RequiredArgsConstructor
public class ChapterController {

    private final ChapterService chapterService;

    @GetMapping
    public List<ChapterDTO> getAll() {
        return chapterService.getAll();
    }
}
