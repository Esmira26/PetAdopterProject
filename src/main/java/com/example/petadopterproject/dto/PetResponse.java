package com.example.petadopterproject.dto;

import lombok.Data;

import java.util.List;

@Data
public class PetResponse {

    private Long id;
    private String name;
    private String species;
    private int age;
    private String gender;
    private boolean vaccinated;
    private boolean available;
    private List<AdoptionRequestResponse> adoptionRequest;
}
