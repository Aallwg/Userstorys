package com.example.crud.service.inters;

import com.example.crud.DTO.VenueDTO;
import com.example.crud.model.VenueModel;

import java.util.List;

public interface VenueService {
    List<VenueDTO> findAll();

    VenueDTO findById(Long id);

    VenueModel save(VenueModel venueModel);

    VenueDTO save(VenueDTO dto);

    VenueDTO update(Long id, VenueDTO dto);

    void deleteById(Long id);
}
