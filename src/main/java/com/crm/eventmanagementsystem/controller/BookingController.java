package com.crm.eventmanagementsystem.controller;

import com.crm.eventmanagementsystem.dto.request.BookingRequestDTO;
import com.crm.eventmanagementsystem.dto.response.BookingResponseDTO;
import com.crm.eventmanagementsystem.payload.ApiResponse;
import com.crm.eventmanagementsystem.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }


    @GetMapping("/my")
    public ResponseEntity<ApiResponse<List<BookingResponseDTO>>> getMyBookings() {
        return ResponseEntity.ok(
                new ApiResponse<>(true,"Bookings fetched",
                        bookingService.getMyBookings())
        );
    }


    @PostMapping
    public ResponseEntity<ApiResponse<BookingResponseDTO>> bookEvent(
            @RequestBody BookingRequestDTO dto) {

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Booking successful",
                        bookingService.bookEvent(dto))
        );
    }
}
