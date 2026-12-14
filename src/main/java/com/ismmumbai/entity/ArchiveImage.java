package com.ismmumbai.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "archive_images")
public class ArchiveImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "image_url", columnDefinition = "TEXT")
    private String imageUrl;

    private String caption;

    @Column(name = "\"year\"")
    private Integer year;

    @Column(name = "uploaded_at")
    private LocalDateTime uploadedAt;
}
