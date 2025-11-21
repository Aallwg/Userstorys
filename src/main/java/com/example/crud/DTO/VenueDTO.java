package com.example.crud.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class VenueDTO {
    private Long id;
    @NotBlank(message = "Name is required")
    @Size (min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;

    @NotBlank(message = "Address is required and cannot be empty")
    private String address;


    @NotBlank(message = "Capacity is required and cannot be empty")
    @Positive (message = "Capacity must be a positive number")
    private String capacity;

}
