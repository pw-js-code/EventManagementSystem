package com.crm.eventmanagementsystem.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class EventResponseDTO {

    private Long id;
    private String title;
    private String description;
    private LocalDate eventDate;
    private String location;
    private double price;
    private double availableSeats;
}
