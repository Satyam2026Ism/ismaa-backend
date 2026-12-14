package com.ismmumbai.dto;

import lombok.Data;

@Data
public class CarouselImageRequest {
    private String imageUrl;
    private String caption;
    private Integer displayOrder;
}
