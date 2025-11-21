package com.example.crud.controller;

import com.example.crud.exception.ResourceNotFoundException;
import com.example.crud.model.VenueModel;
import com.example.crud.repository.VenueRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/venues")
public class VenueController {

    private final VenueRepository venueRepository;

    public VenueController(VenueRepository venueRepository) {
        this.venueRepository = venueRepository;
    }

    @GetMapping
    public List<VenueModel> getAll() {
        return venueRepository.findAll();
    }

    @GetMapping("/{id}")
    public VenueModel getById(@PathVariable Long id) {
        return venueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venue with ID " + id + " not found"));
    }

    @PostMapping
    public ResponseEntity<VenueModel> create(@RequestBody VenueModel venueModel) {
        VenueModel saved = venueRepository.save(venueModel);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public VenueModel update(@PathVariable Long id, @RequestBody VenueModel venueModel) {
        venueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venue with ID " + id + " not found"));

        venueModel.setId(id);
        return venueRepository.save(venueModel);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        venueRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
