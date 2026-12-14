package com.ismmumbai.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "chapters")
public class Chapter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(columnDefinition = "TEXT")
    private String address;

    private String website;

    private String email;

    @Column(name = "contact_no")
    private String contactNo;

    @Column(name = "photo_url", columnDefinition = "TEXT")
    private String photoUrl;

    @Column(name = "display_order")
    private Integer displayOrder;
}
