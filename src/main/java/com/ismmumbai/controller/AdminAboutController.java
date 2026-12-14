package com.ismmumbai.controller;

import com.ismmumbai.dto.AboutSectionDTO;
import com.ismmumbai.dto.AboutSectionRequest;
import com.ismmumbai.service.AboutService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/about")
@RequiredArgsConstructor
public class AdminAboutController {

    private final AboutService aboutService;

    @GetMapping
    public List<AboutSectionDTO> getAll() {
        return aboutService.getAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AboutSectionDTO create(@RequestBody AboutSectionRequest req) {
        return aboutService.create(req);
    }

    @PutMapping("/{id}")
    public AboutSectionDTO update(@PathVariable Long id,
                                  @RequestBody AboutSectionRequest req) {
        return aboutService.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        aboutService.delete(id);
    }
}
