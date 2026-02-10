package com.crm.eventmanagementsystem.service;

import com.crm.eventmanagementsystem.model.Event;
import com.crm.eventmanagementsystem.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    private final EventRepository repo;

    public EventService(EventRepository repo){
        this.repo = repo;
    }

    public List<Event> getAll(){
        return repo.findAll();
    }

    public Event save(Event e){
        return repo.save(e);
    }

    public void delete(Long id){
        repo.deleteById(id);
    }
}