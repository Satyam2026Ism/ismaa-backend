package com.ismmumbai.dto;

import lombok.Data;

@Data
public class MemberRequest {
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
}
