package com.crm.eventmanagementsystem.service;

import com.crm.eventmanagementsystem.dto.request.BookingRequestDTO;
import com.crm.eventmanagementsystem.dto.response.BookingResponseDTO;

import java.util.List;

public interface BookingService {

    BookingResponseDTO bookEvent(BookingRequestDTO dto);
    List<BookingResponseDTO> getMyBookings();
}
