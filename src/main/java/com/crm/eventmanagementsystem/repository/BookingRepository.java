package com.crm.eventmanagementsystem.repository;

import com.crm.eventmanagementsystem.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking,Long> {
    List<Booking> findByUserId(Long userid);
    boolean existsByUserIdAndEventId(Long userId, Long eventId);
}
