package com.example.petadopterproject.service;

import com.example.petadopterproject.dto.PetRequest;
import com.example.petadopterproject.dto.PetResponse;
import com.example.petadopterproject.exception.custom.PetHasRequestsException;
import com.example.petadopterproject.exception.custom.PetNotFoundException;
import com.example.petadopterproject.mapper.PetMapper;
import com.example.petadopterproject.model.Pet;
import com.example.petadopterproject.repository.PetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PetService {

    private final PetRepository petRepository;
    private final PetMapper petMapper;

    public PetService(PetRepository petRepository, PetMapper petMapper) {
        this.petRepository = petRepository;
        this.petMapper = petMapper;
    }

    @Transactional
    public PetResponse createPet(PetRequest petRequest) {
        Pet pet = petMapper.toEntity(petRequest);
        petRepository.save(pet);
        return petMapper.toDto(pet);
    }

    @Transactional
    public PetResponse updatePet(Long id, PetRequest petRequest) {
        Pet petId = findPetId(id);
        petMapper.updatePetFromRequest(petRequest, petId);
        petRepository.save(petId);
        return petMapper.toDto(petId);
    }

    public void deletePet(Long id) {
        Pet petId =  findPetId(id);
        if (!petId.getAdoptionRequest().isEmpty()){
            throw new PetHasRequestsException("Pet already has an adoption request");
        }
        petRepository.delete(petId);
    }

    @Transactional(readOnly = true)
    public PetResponse findPetById(Long id) {
        Pet petId = findPetId(id);
        return petMapper.toDto(petId);
    }

    @Transactional(readOnly = true)
    public List<PetResponse> findAllPets(){
        return petRepository.findAll()
                .stream()
                .map(petMapper::toDto)
                .collect(Collectors.toList());
    }

    private Pet findPetId(Long id){
        return petRepository.findById(id)
                .orElseThrow(() -> new PetNotFoundException("Pet not found"));
    }
}
