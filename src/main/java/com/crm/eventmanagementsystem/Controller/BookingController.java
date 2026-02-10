package com.crm.eventmanagementsystem.Controller;

import com.crm.eventmanagementsystem.model.Booking;
import com.crm.eventmanagementsystem.service.BookingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookings")
@CrossOrigin("*")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService s){
        service=s;
    }

    @PostMapping
    public Booking book(@RequestParam Long userId,
                        @RequestParam Long eventId){
        return service.book(userId,eventId);
    }
}
