package com.example.crud.DTO;

import com.example.crud.model.EventModel;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class EventDTO extends EventModel {
    private Long id;

    @NotNull(message = "The name of the event is required.")
    @NotBlank(message = "The name of the event is required.")
    private String name;


    @Future(message = "The date must be in the future")
    private LocalDateTime date;


    @NotNull(message = "Venue ID is required")
    private Long venueId;




}
