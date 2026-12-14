package com.ismmumbai.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChapterDTO {
    private Long id;
    private String name;
    private String address;
    private String website;
    private String email;
    private String contactNo;
    private String photoUrl;
    private Integer displayOrder;
}
