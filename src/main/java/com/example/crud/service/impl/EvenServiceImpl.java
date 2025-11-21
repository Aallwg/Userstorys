package com.example.crud.service.impl;

import com.example.crud.DTO.EventDTO;
import com.example.crud.model.EventModel;
import com.example.crud.repository.EvenRepository;
import com.example.crud.service.inters.EvenService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EvenServiceImpl implements EvenService {

    private final EvenRepository evenRepository;

    public EvenServiceImpl(EvenRepository evenRepository) {
        this.evenRepository = evenRepository;
    }

    // ---------- MAPPERS ----------
    private EventDTO toDTO(EventModel eventModel) {
        EventDTO dto = new EventDTO();
        dto.setId(eventModel.getId());
        dto.setName(eventModel.getName());
        dto.setDate(eventModel.getDate());
        return dto;
    }

    private EventModel toModel(EventDTO dto) {
        EventModel model = new EventModel();
        model.setId(dto.getId());
        model.setName(dto.getName());
        model.setDate(dto.getDate());
        return model;
    }

    // ---------- SERVICE METHODS ----------

    @Override
    public List<EventDTO> findAll() {
        return evenRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<EventDTO> findById(Long id) {
        return evenRepository.findById(id)
                .map(this::toDTO);
    }

    @Override
    public EventModel save(EventModel eventModel) {
        return evenRepository.save(eventModel);
    }

    @Override
    public void deleteById(Long id) {
        evenRepository.deleteById(id);
    }
}
