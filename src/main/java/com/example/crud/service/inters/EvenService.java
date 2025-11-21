package com.example.crud.service.inters;

import com.example.crud.DTO.EventDTO;
import com.example.crud.model.EventModel;

import java.util.List;
import java.util.Optional;

public interface EvenService {
    List<EventDTO> findAll();

    Optional<EventDTO> findById(Long id);

    EventModel save(EventModel eventModel);

    void deleteById(Long id);


}
