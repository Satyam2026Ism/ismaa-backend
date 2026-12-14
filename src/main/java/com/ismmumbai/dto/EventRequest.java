package com.ismmumbai.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class EventRequest {
    private String title;
    private String description;
    private LocalDate eventDate;
    private Integer displayOrder;
}
