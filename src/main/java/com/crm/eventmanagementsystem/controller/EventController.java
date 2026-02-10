package com.crm.eventmanagementsystem.controller;

import com.crm.eventmanagementsystem.dto.request.EventRequestDTO;
import com.crm.eventmanagementsystem.dto.response.EventResponseDTO;
import com.crm.eventmanagementsystem.payload.ApiResponse;
import com.crm.eventmanagementsystem.service.EventService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/events")
@CrossOrigin("*")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }


    @GetMapping
    public ResponseEntity<ApiResponse<List<EventResponseDTO>>> getAllEvents() {
        return ResponseEntity.ok(
                new ApiResponse<>(true,"Events fetched",
                        eventService.getAllEvents())
        );
    }



    @PostMapping
    public ResponseEntity<ApiResponse<EventResponseDTO>> createEvent(
            @Valid @RequestBody EventRequestDTO requestDTO
    ) {
        EventResponseDTO responseDTO = eventService.createEvent(requestDTO);

        ApiResponse<EventResponseDTO> response =
                new ApiResponse<>(true, "Event created successfully", responseDTO);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
