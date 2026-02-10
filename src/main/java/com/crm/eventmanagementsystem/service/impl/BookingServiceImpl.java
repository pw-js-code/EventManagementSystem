package com.crm.eventmanagementsystem.service.impl;

import com.crm.eventmanagementsystem.dto.request.BookingRequestDTO;
import com.crm.eventmanagementsystem.dto.response.BookingResponseDTO;
import com.crm.eventmanagementsystem.exception.ResourceNotFoundException;
import com.crm.eventmanagementsystem.model.Booking;
import com.crm.eventmanagementsystem.model.Event;
import com.crm.eventmanagementsystem.model.User;
import com.crm.eventmanagementsystem.repository.BookingRepository;
import com.crm.eventmanagementsystem.repository.EventRepository;
import com.crm.eventmanagementsystem.repository.UserRepository;
import com.crm.eventmanagementsystem.service.BookingService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
//@Transactional

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepo;
    private final UserRepository userRepo;
    private final EventRepository eventRepo;

    public BookingServiceImpl(BookingRepository b,
                              UserRepository u,
                              EventRepository e) {
        bookingRepo = b;
        userRepo = u;
        eventRepo = e;
    }

    @Override
    public BookingResponseDTO bookEvent(BookingRequestDTO dto) {

        // Get logged-in user's email from JWT
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        // Fetch user from DB
        User user = userRepo.findByEmail(email);
        if (user == null) {
            throw new ResourceNotFoundException("User not found");
        }

        // Fetch event
        Event event = eventRepo.findById(dto.getEventId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Event not found")
                );
        // Prevent double booking
        if (bookingRepo.existsByUserIdAndEventId(user.getId(), event.getId())) {
            throw new RuntimeException("You have already booked this event");
        }


        // Check seat availability
        if (event.getAvailableSeats() <= 0) {
            throw new RuntimeException("No seats available for this event");
        }

        // Reduce seat count
        event.setAvailableSeats(event.getAvailableSeats() - 1);
        eventRepo.save(event);

        // Create booking
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setEvent(event);
        booking.setBookingDate(LocalDate.now());

        Booking saved = bookingRepo.save(booking);

        // Return response
        return BookingResponseDTO.builder()
                .bookingId(saved.getId())
                .userEmail(user.getEmail())
                .eventTitle(event.getTitle())
                .bookingDate(saved.getBookingDate())
                .build();
    }

    @Override
    public List<BookingResponseDTO> getMyBookings() {
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User user = userRepo.findByEmail(email);

        if (user == null) {
            throw new ResourceNotFoundException("User not found");
        }

        return bookingRepo.findByUserId(user.getId())
                .stream()
                .map(booking -> BookingResponseDTO.builder()
                        .bookingId(booking.getId())
                        .userEmail(booking.getUser().getEmail())
                        .eventTitle(booking.getEvent().getTitle())
                        .bookingDate(booking.getBookingDate())
                        .build())
                .collect(Collectors.toList());
    }
}