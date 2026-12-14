package com.ismmumbai.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CommitteeMemberDTO {

    // Committee-specific fields
    private Long id;
    private String post;
    private Integer displayOrder;

    // Flattened member fields
    private Long memberId;
    private Integer slNo;
    private String name;
    private String lmNo;
    private Integer batch;
    private String discipline;
    private String degree;
    private String residentialAddress;
    private String contactNos;
    private String emailIds;
    private String spouseName;
    private String employmentStatus;
    private String memberCategory;
    private Boolean passedAway;
    private String photoUrl;
    private LocalDateTime createdAt;
}
