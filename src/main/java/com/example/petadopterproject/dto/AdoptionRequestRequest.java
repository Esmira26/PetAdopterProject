package com.example.petadopterproject.dto;

import com.example.petadopterproject.enums.AdoptionEnum;
import lombok.Data;

@Data
public class AdoptionRequestRequest {
    private AdoptionEnum adoptionEnum;
}
