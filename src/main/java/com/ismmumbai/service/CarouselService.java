package com.ismmumbai.service;

import com.ismmumbai.dto.CarouselImageDTO;
import com.ismmumbai.dto.CarouselImageRequest;
import com.ismmumbai.entity.CarouselImage;
import com.ismmumbai.repository.CarouselImageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CarouselService {

    private final CarouselImageRepository carouselImageRepository;

    public List<CarouselImageDTO> getAll() {
        return carouselImageRepository.findAllByOrderByDisplayOrderAsc()
                .stream().map(CarouselService::toDTO).toList();
    }

    @Transactional
    public CarouselImageDTO create(CarouselImageRequest req) {
        CarouselImage img = new CarouselImage();
        apply(img, req);
        return toDTO(carouselImageRepository.save(img));
    }

    @Transactional
    public CarouselImageDTO update(Long id, CarouselImageRequest req) {
        CarouselImage img = findOrThrow(id);
        apply(img, req);
        return toDTO(carouselImageRepository.save(img));
    }

    @Transactional
    public void delete(Long id) {
        findOrThrow(id);
        carouselImageRepository.deleteById(id);
    }

    private CarouselImage findOrThrow(Long id) {
        return carouselImageRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Carousel image not found: " + id));
    }

    private static void apply(CarouselImage img, CarouselImageRequest req) {
        img.setImageUrl(req.getImageUrl());
        img.setCaption(req.getCaption());
        img.setDisplayOrder(req.getDisplayOrder());
    }

    private static CarouselImageDTO toDTO(CarouselImage e) {
        return CarouselImageDTO.builder()
                .id(e.getId())
                .imageUrl(e.getImageUrl())
                .caption(e.getCaption())
                .displayOrder(e.getDisplayOrder())
                .build();
    }
}
