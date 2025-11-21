package com.example.crud.repository;

import com.example.crud.model.EventModel;

import java.util.List;
import java.util.Optional;

public interface EvenRepository {
    List<EventModel> findAll();

    Optional<EventModel> findById(Long id);

    EventModel save(EventModel evenModel);

    void deleteById(Long id);
}
