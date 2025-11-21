package com.example.crud.memory;

import com.example.crud.exception.ResourceNotFoundException;
import com.example.crud.model.EventModel;
import com.example.crud.repository.EvenRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class EvenRepositoryMemory implements EvenRepository {

    private final List<EventModel> events = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public List<EventModel> findAll() {
        return events;
    }

    @Override
    public Optional<EventModel> findById(Long id) {
        return events.stream()
                .filter(event -> event.getId().equals(id))
                .findFirst();
    }

    @Override
    public EventModel save(EventModel eventModel) {
        if (eventModel.getId() == null) {
            eventModel.setId(idGenerator.getAndIncrement());
            events.add(eventModel);
        } else {
            events.removeIf(event -> event.getId().equals(eventModel.getId()));
            events.add(eventModel);
        }
        return eventModel;
    }

    @Override
    public void deleteById(Long id) {
        boolean removed = events.removeIf(event -> event.getId().equals(id));
        if (!removed) {
            throw new ResourceNotFoundException("Event with ID " + id + " not found");
        }
    }
}
