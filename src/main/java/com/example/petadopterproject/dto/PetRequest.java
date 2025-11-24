package com.example.petadopterproject.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class PetRequest {
    @NotBlank(message = "name is not blank")
    @Size(min = 3, max = 20, message = "name must be 3 and 20")
    private String name;

    @NotNull(message = "species is not null")
    private String species;

    @Positive(message = "Age must be positive")
    private int age;

    @NotEmpty(message = "Gender is not empty")
    private String gender;

    @NotNull(message = "Vaccinated must not be null")
    private boolean vaccinated;

    @NotNull(message = "Available must not be null")
    private boolean available;
}
