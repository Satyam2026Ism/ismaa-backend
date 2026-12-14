package com.ismmumbai.dto;

import lombok.Data;

@Data
public class BookingStatusUpdateRequest {
    private String status;
    private String adminNotes;
}
