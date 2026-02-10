package com.crm.eventmanagementsystem.dto.response;


import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
@Data
@Builder
public class BookingResponseDTO {
    private Long bookingId;
    private String userEmail;
    private String eventTitle;
    private LocalDate bookingDate;

}
