package com.ismmumbai.dto;

import lombok.Data;

@Data
public class CommitteeMemberRequest {
    private Long memberId;
    private String post;
    private Integer displayOrder;
}
