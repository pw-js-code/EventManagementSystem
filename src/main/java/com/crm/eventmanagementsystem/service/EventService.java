package com.crm.eventmanagementsystem.service;

import com.crm.eventmanagementsystem.dto.request.EventRequestDTO;
import com.crm.eventmanagementsystem.dto.response.EventResponseDTO;

import java.util.List;

public interface EventService {

    EventResponseDTO createEvent(EventRequestDTO requestDTO);
    List<EventResponseDTO> getAllEvents();
}
