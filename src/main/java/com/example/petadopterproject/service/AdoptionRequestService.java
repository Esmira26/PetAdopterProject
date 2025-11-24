package com.example.petadopterproject.service;

import com.example.petadopterproject.dto.AdoptionRequestRequest;
import com.example.petadopterproject.dto.AdoptionRequestResponse;
import com.example.petadopterproject.exception.custom.AdopterNotFoundException;
import com.example.petadopterproject.exception.custom.AdoptionRequestNotFoundException;
import com.example.petadopterproject.exception.custom.PetNotAvailableException;
import com.example.petadopterproject.exception.custom.PetNotFoundException;
import com.example.petadopterproject.mapper.AdoptionRequestMapper;
import com.example.petadopterproject.model.Adopter;
import com.example.petadopterproject.model.AdoptionRequest;
import com.example.petadopterproject.model.Pet;
import com.example.petadopterproject.repository.AdopterRepository;
import com.example.petadopterproject.repository.AdoptionRequestRepository;
import com.example.petadopterproject.repository.PetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdoptionRequestService {

    private final AdoptionRequestRepository adoptionRequestRepository;
    private final PetRepository petRepository;
    private final AdopterRepository adopterRepository;
    private final AdoptionRequestMapper  adoptionRequestMapper;

    public AdoptionRequestService(AdoptionRequestRepository adoptionRequestRepository, PetRepository petRepository, AdopterRepository adopterRepository, AdoptionRequestMapper adoptionRequestMapper) {
        this.adoptionRequestRepository = adoptionRequestRepository;
        this.petRepository = petRepository;
        this.adopterRepository = adopterRepository;
        this.adoptionRequestMapper = adoptionRequestMapper;
    }

    @Transactional
    public AdoptionRequestResponse createAdoption(Long petId, Long adopterId, AdoptionRequestRequest request) throws PetNotAvailableException {
        Pet pet = petRepository.findById(petId)
                .orElseThrow(() -> new PetNotFoundException("Pet not found"));

        Adopter adopter = adopterRepository.findById(adopterId)
                .orElseThrow(() -> new AdopterNotFoundException("Adopter not found"));

        if (!pet.isAvailable()){
            throw new PetNotAvailableException("Pet not available");
        }

        AdoptionRequest adoptionRequest = new AdoptionRequest();
        adoptionRequest.setPet(pet);
        adoptionRequest.setAdopter(adopter);
        adoptionRequest.setRequestDate(LocalDate.now());
        adoptionRequest.setAdoptionEnum(request.getAdoptionEnum());

        adoptionRequestRepository.save(adoptionRequest);
        return adoptionRequestMapper.toDto(adoptionRequest);
    }

    @Transactional
    public AdoptionRequestResponse updateAdoption(AdoptionRequestRequest request, Long id, Long newPetId, Long newAdopterId) throws PetNotFoundException, AdopterNotFoundException, AdoptionRequestNotFoundException {
        Pet pet = petRepository.findById(newPetId)
                .orElseThrow(() -> new PetNotFoundException("Pet not found"));

        Adopter adopter = adopterRepository.findById(newAdopterId)
                .orElseThrow(() -> new AdopterNotFoundException("Adopter not found"));

        AdoptionRequest adoptionRequest = adoptionRequestRepository.findById(id)
                .orElseThrow(() -> new AdoptionRequestNotFoundException("AdoptionRequest not found"));

        adoptionRequest.setPet(pet);
        adoptionRequest.setAdopter(adopter);
        adoptionRequest.setRequestDate(LocalDate.now());
        adoptionRequest.setAdoptionEnum(request.getAdoptionEnum());

        adoptionRequestRepository.save(adoptionRequest);
        return adoptionRequestMapper.toDto(adoptionRequest);
    }

    public void deleteAdoptionRequest(Long id) throws AdoptionRequestNotFoundException{
        AdoptionRequest adoptionRequest = adoptionRequestRepository.findById(id)
                .orElseThrow(() -> new AdoptionRequestNotFoundException("AdoptionRequest not found"));

       adoptionRequestRepository.delete(adoptionRequest);
    }

    @Transactional(readOnly = true)
    public List<AdoptionRequestResponse> getAdoptionRequest(){
        return adoptionRequestRepository.findAll()
                .stream()
                .map(adoptionRequestMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public AdoptionRequestResponse getAdoptionRequestById(Long id) throws AdoptionRequestNotFoundException{
        AdoptionRequest adoptionRequest = adoptionRequestRepository.findById(id)
                .orElseThrow(() -> new AdoptionRequestNotFoundException("AdoptionRequest not found"));
        return adoptionRequestMapper.toDto(adoptionRequest);
    }
}
