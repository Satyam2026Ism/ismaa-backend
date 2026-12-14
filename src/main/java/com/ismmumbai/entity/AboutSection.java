package com.ismmumbai.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "about_sections")
public class AboutSection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "section_key", unique = true)
    private String sectionKey;

    @Column(columnDefinition = "TEXT")
    private String content;
}
