package com.example.petadopterproject.dto;

import com.example.petadopterproject.enums.AdoptionEnum;
import lombok.Data;

import java.time.LocalDate;

@Data
public class AdoptionRequestResponse {

    private Long id;
    private LocalDate requestDate;
    private AdoptionEnum adoptionEnum;
    private Long petId;
    private Long adopterId;
}
