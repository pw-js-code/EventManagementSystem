package com.crm.eventmanagementsystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDate;

@Data
public class EventRequestDTO {

    @NotBlank(message = "Event title is required")
    private String title;

    @NotBlank(message = "Event description is required")
    private String description;

    @NotNull(message = "Event date is required")
    private LocalDate eventDate;

    @NotBlank(message = "Location is required")
    private String location;

    @NotNull
    @Positive
    private double price;

    @NotNull
    @Positive
    private int availableSeats;


}




