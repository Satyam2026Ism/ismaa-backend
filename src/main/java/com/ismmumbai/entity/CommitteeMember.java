package com.ismmumbai.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "committee_members")
public class CommitteeMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private Member member;

    private String post;

    @Column(name = "display_order")
    private Integer displayOrder;
}
