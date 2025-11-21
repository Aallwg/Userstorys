package com.example.crud.memory;

import com.example.crud.model.VenueModel;
import com.example.crud.repository.VenueRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository

public class VenueRepositoryMemory implements VenueRepository {
 private final List<VenueModel> venues = new ArrayList<>();
 private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public List<VenueModel> findAll() {
        return venues;
    }


    @Override
    public Optional<VenueModel> findById(Long id) {
        return venues.stream()
                .filter(venue -> venue.getId().equals(id))
                .findFirst();
    }

    public VenueModel save(VenueModel venueModel) {
        if (venueModel.getId() == null) {
            venueModel.setId(idGenerator.getAndIncrement());
            venues.add(venueModel);
        } else {
            venues.removeIf(v -> v.getId().equals(venueModel.getId()));
            venues.add(venueModel);
        }
        return venueModel;
    }



    @Override
    public void deleteById(Long id) {
        venues.removeIf(v -> v.getId().equals(id));
}
}
