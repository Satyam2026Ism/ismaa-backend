package com.ismmumbai.dto;

import lombok.Data;

@Data
public class ArchiveImageRequest {
    private String imageUrl;
    private String caption;
    private Integer year;
}
