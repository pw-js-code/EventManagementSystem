package com.crm.eventmanagementsystem.service.impl;

import com.crm.eventmanagementsystem.dto.request.EventRequestDTO;
import com.crm.eventmanagementsystem.dto.response.EventResponseDTO;
import com.crm.eventmanagementsystem.model.Event;
import com.crm.eventmanagementsystem.repository.EventRepository;
import com.crm.eventmanagementsystem.service.EventService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;

    public EventServiceImpl(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }
    @Override
    public EventResponseDTO createEvent(EventRequestDTO dto) {
        Event event = new Event();
        event.setTitle(dto.getTitle());
        event.setDescription(dto.getDescription());
        event.setEventDate(dto.getEventDate());
        event.setLocation(dto.getLocation());
        event.setPrice(dto.getPrice());
        event.setAvailableSeats(dto.getAvailableSeats());

        Event savedEvent = eventRepository.save(event);

        return EventResponseDTO.builder()
                .id(savedEvent.getId())
                .title(savedEvent.getTitle())
                .description(savedEvent.getDescription())
                .eventDate(savedEvent.getEventDate())
                .location(savedEvent.getLocation())
                .price(savedEvent.getPrice())
                .availableSeats(savedEvent.getAvailableSeats())
                .build();
    }

    @Override
    public List<EventResponseDTO> getAllEvents() {
        return eventRepository.findAll()
                .stream()
                .map(event -> EventResponseDTO.builder()
                        .id(event.getId())
                        .title(event.getTitle())
                        .description(event.getDescription())
                        .eventDate(event.getEventDate())
                        .location(event.getLocation())
                        .build())
                .collect(Collectors.toList());
    }
}
