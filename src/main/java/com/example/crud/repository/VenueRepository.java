package com.example.crud.repository;

import com.example.crud.model.VenueModel;

import java.util.List;
import java.util.Optional;

public interface VenueRepository {
    List<VenueModel> findAll();

    Optional<VenueModel> findById(Long id);

    VenueModel save(VenueModel venueModel);

    void deleteById(Long id);
}
