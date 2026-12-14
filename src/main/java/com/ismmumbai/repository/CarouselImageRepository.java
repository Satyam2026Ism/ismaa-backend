package com.ismmumbai.repository;

import com.ismmumbai.entity.CarouselImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarouselImageRepository extends JpaRepository<CarouselImage, Long> {

    List<CarouselImage> findAllByOrderByDisplayOrderAsc();
}
