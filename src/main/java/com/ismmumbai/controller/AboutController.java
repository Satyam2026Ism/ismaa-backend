package com.ismmumbai.controller;

import com.ismmumbai.dto.AboutSectionDTO;
import com.ismmumbai.service.AboutService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/about")
@RequiredArgsConstructor
public class AboutController {

    private final AboutService aboutService;

    @GetMapping
    public List<AboutSectionDTO> getAll() {
        return aboutService.getAll();
    }
}
