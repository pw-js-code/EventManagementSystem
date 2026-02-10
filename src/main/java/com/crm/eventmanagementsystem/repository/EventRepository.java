package com.crm.eventmanagementsystem.repository;

import com.crm.eventmanagementsystem.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event,Long> {}