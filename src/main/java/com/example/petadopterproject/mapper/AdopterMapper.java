package com.example.petadopterproject.mapper;

import com.example.petadopterproject.dto.AdopterRequest;
import com.example.petadopterproject.dto.AdopterResponse;
import com.example.petadopterproject.model.Adopter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = {AdoptionRequestMapper.class})
public interface AdopterMapper {

    @Mapping(target = "id", ignore = true)
    Adopter toEntity(AdopterRequest adopterRequest);

    AdopterResponse toDto(Adopter adopter);

    @Mapping(target = "id", ignore = true)
    void updateAdopterFromRequest(AdopterRequest adopterRequest, @MappingTarget Adopter adopter);
}
