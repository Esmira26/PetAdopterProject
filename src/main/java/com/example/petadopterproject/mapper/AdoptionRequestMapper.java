package com.example.petadopterproject.mapper;

import com.example.petadopterproject.dto.AdoptionRequestResponse;
import com.example.petadopterproject.model.AdoptionRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AdoptionRequestMapper {

    @Mapping(source = "pet.id", target = "petId")
    @Mapping(source = "adopter.id", target = "adopterId")
    AdoptionRequestResponse toDto(AdoptionRequest adoptionRequest);

}
