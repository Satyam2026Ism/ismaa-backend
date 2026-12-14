package com.ismmumbai.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "carousel_images")
public class CarouselImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "image_url", columnDefinition = "TEXT")
    private String imageUrl;

    private String caption;

    @Column(name = "display_order")
    private Integer displayOrder;
}
