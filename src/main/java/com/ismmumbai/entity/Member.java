package com.ismmumbai.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "members")
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sl_no")
    private Integer slNo;

    private String name;

    @Column(name = "lm_no")
    private String lmNo;

    private Integer batch;

    private String discipline;

    private String degree;

    @Column(name = "residential_address", columnDefinition = "TEXT")
    private String residentialAddress;

    @Column(name = "contact_nos")
    private String contactNos;

    @Column(name = "email_ids")
    private String emailIds;

    @Column(name = "spouse_name")
    private String spouseName;

    @Column(name = "employment_status")
    private String employmentStatus;

    @Column(name = "member_category")
    private String memberCategory;

    @Column(name = "passed_away", nullable = false)
    private Boolean passedAway = false;

    @Column(name = "photo_url", columnDefinition = "TEXT")
    private String photoUrl;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
