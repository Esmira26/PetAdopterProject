package com.example.petadopterproject.mapper;

import com.example.petadopterproject.dto.PetRequest;
import com.example.petadopterproject.dto.PetResponse;
import com.example.petadopterproject.model.Pet;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = {AdoptionRequestMapper.class})
public interface PetMapper {

    @Mapping(target = "id", ignore = true)
    Pet toEntity(PetRequest petRequest);

    PetResponse  toDto(Pet pet);

    @Mapping(target = "id", ignore = true)
    void updatePetFromRequest(PetRequest petRequest, @MappingTarget Pet pet);
}