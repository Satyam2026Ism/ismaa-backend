package com.ismmumbai.dto;

import lombok.Data;

@Data
public class ChapterRequest {
    private String name;
    private String address;
    private String website;
    private String email;
    private String contactNo;
    private String photoUrl;
    private Integer displayOrder;
}
