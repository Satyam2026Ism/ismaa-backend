package com.ismmumbai.controller;

import com.ismmumbai.dto.EventDTO;
import com.ismmumbai.dto.EventImageDTO;
import com.ismmumbai.dto.EventImageRequest;
import com.ismmumbai.dto.EventRequest;
import com.ismmumbai.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/events")
@RequiredArgsConstructor
public class AdminEventController {

    private final EventService eventService;

    @GetMapping
    public List<EventDTO> getAll() {
        return eventService.getAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EventDTO create(@RequestBody EventRequest req) {
        return eventService.create(req);
    }

    @PutMapping("/{id}")
    public EventDTO update(@PathVariable Long id, @RequestBody EventRequest req) {
        return eventService.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        eventService.delete(id);
    }

    // ---- Image sub-resource ----

    @PostMapping("/{id}/images")
    @ResponseStatus(HttpStatus.CREATED)
    public EventImageDTO addImage(@PathVariable Long id,
                                   @RequestBody EventImageRequest req) {
        return eventService.addImage(id, req);
    }

    @DeleteMapping("/images/{imageId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteImage(@PathVariable Long imageId) {
        eventService.deleteImage(imageId);
    }
}
