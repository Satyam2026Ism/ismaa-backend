package com.ismmumbai.service;

import com.ismmumbai.dto.EventDTO;
import com.ismmumbai.dto.EventImageDTO;
import com.ismmumbai.dto.EventImageRequest;
import com.ismmumbai.dto.EventRequest;
import com.ismmumbai.entity.Event;
import com.ismmumbai.entity.EventImage;
import com.ismmumbai.repository.EventImageRepository;
import com.ismmumbai.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EventService {

    private final EventRepository eventRepository;
    private final EventImageRepository eventImageRepository;

    // ----------------------------------------------------------------
    // Read
    // ----------------------------------------------------------------

    public List<EventDTO> getAll() {
        return eventRepository.findAllByOrderByDisplayOrderAsc()
                .stream().map(this::toDTO).toList();
    }

    // ----------------------------------------------------------------
    // Admin write — events
    // ----------------------------------------------------------------

    @Transactional
    public EventDTO create(EventRequest req) {
        Event e = new Event();
        apply(e, req);
        return toDTO(eventRepository.save(e));
    }

    @Transactional
    public EventDTO update(Long id, EventRequest req) {
        Event e = findEventOrThrow(id);
        apply(e, req);
        return toDTO(eventRepository.save(e));
    }

    @Transactional
    public void delete(Long id) {
        findEventOrThrow(id);
        eventRepository.deleteById(id);   // event_images cascade in DB
    }

    // ----------------------------------------------------------------
    // Admin write — images
    // ----------------------------------------------------------------

    @Transactional
    public EventImageDTO addImage(Long eventId, EventImageRequest req) {
        Event event = findEventOrThrow(eventId);
        EventImage img = new EventImage();
        img.setEvent(event);
        img.setImageUrl(req.getImageUrl());
        img.setCaption(req.getCaption());
        return toImageDTO(eventImageRepository.save(img));
    }

    @Transactional
    public void deleteImage(Long imageId) {
        if (!eventImageRepository.existsById(imageId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Event image not found: " + imageId);
        }
        eventImageRepository.deleteById(imageId);
    }

    // ----------------------------------------------------------------
    // Helpers
    // ----------------------------------------------------------------

    private Event findEventOrThrow(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Event not found: " + id));
    }

    private static void apply(Event e, EventRequest req) {
        e.setTitle(req.getTitle());
        e.setDescription(req.getDescription());
        e.setEventDate(req.getEventDate());
        e.setDisplayOrder(req.getDisplayOrder());
    }

    private EventDTO toDTO(Event e) {
        List<EventImageDTO> images = eventImageRepository.findByEventId(e.getId())
                .stream().map(EventService::toImageDTO).toList();
        return EventDTO.builder()
                .id(e.getId())
                .title(e.getTitle())
                .description(e.getDescription())
                .eventDate(e.getEventDate())
                .displayOrder(e.getDisplayOrder())
                .images(images)
                .build();
    }

    static EventImageDTO toImageDTO(EventImage img) {
        return EventImageDTO.builder()
                .id(img.getId())
                .imageUrl(img.getImageUrl())
                .caption(img.getCaption())
                .build();
    }
}
