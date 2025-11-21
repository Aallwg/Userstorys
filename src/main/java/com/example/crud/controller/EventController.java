package com.example.crud.controller;

import com.example.crud.exception.ResourceNotFoundException;
import com.example.crud.model.EventModel;
import com.example.crud.repository.EvenRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/events")
public class EventController {

    private final EvenRepository evenRepository;

    public EventController(EvenRepository evenRepository) {
        this.evenRepository = evenRepository;
    }

    // 200 OK
    @GetMapping
    public ResponseEntity<List<EventModel>> getAll() {
        return ResponseEntity.ok(evenRepository.findAll());
    }

    // 200 OK o 404 Not Found
    @GetMapping("/{id}")
    public ResponseEntity<EventModel> getById(@PathVariable Long id) {
        EventModel event = evenRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event with ID " + id + " not found"));

        return ResponseEntity.ok(event);
    }

    // 201 Created
    @PostMapping
    public ResponseEntity<EventModel> create(@RequestBody EventModel eventModel) {
        EventModel saved = evenRepository.save(eventModel);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // 200 OK o 404 Not Found
    @PutMapping("/{id}")
    public ResponseEntity<EventModel> update(@PathVariable Long id, @RequestBody EventModel eventModel) {
        evenRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event with ID " + id + " not found"));

        eventModel.setId(id);
        EventModel updated = evenRepository.save(eventModel);
        return ResponseEntity.ok(updated);
    }

    // 204 No Content o 404 Not Found
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        evenRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event with ID " + id + " not found"));

        evenRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
