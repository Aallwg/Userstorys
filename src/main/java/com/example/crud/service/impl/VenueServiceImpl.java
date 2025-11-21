package com.example.crud.service.impl;

import com.example.crud.DTO.VenueDTO;
import com.example.crud.model.VenueModel;
import com.example.crud.repository.VenueRepository;
import com.example.crud.service.inters.VenueService;
import com.example.crud.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public abstract class VenueServiceImpl implements VenueService {

    private final VenueRepository venueRepository;

    public VenueServiceImpl(VenueRepository venueRepository) {
        this.venueRepository = venueRepository;
    }

    @Override
    public List<VenueDTO> findAll() {
        return venueRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public VenueDTO findById(Long id) {
        VenueModel venue = venueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found"));
        return toDTO(venue);
    }

    @Override
    public VenueDTO save(VenueDTO dto) {
        VenueModel venue = toModel(dto);
        venue.setId(null); // para crear un nuevo id
        return toDTO(venueRepository.save(venue));
    }




    @Override
    public VenueDTO update(Long id, VenueDTO dto) {
        VenueModel existing = venueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found"));

        existing.setName(dto.getName());
        existing.setAddress(dto.getAddress());
        existing.setCapacity(dto.getCapacity());

        return toDTO(venueRepository.save(existing));
    }

    @Override
    public void deleteById(Long id) {
        venueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found"));
        venueRepository.deleteById(id);
    }

    // ---------------------------
    //          MAPPERS
    // ---------------------------

    private VenueDTO toDTO(VenueModel venue) {
        VenueDTO dto = new VenueDTO();
        dto.setId(venue.getId());
        dto.setName(venue.getName());
        dto.setAddress(venue.getAddress());
        dto.setCapacity(venue.getCapacity());
        return dto;
    }

    private VenueModel toModel(VenueDTO dto) {
        VenueModel model = new VenueModel();
        model.setId(dto.getId());
        model.setName(dto.getName());
        model.setAddress(dto.getAddress());
        model.setCapacity(dto.getCapacity());
        return model;
    }
}
