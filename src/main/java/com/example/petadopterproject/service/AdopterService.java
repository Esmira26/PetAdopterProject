package com.example.petadopterproject.service;

import com.example.petadopterproject.dto.AdopterRequest;
import com.example.petadopterproject.dto.AdopterResponse;
import com.example.petadopterproject.dto.PetRequest;
import com.example.petadopterproject.dto.PetResponse;
import com.example.petadopterproject.exception.custom.AdopterHasRequestsException;
import com.example.petadopterproject.exception.custom.AdopterNotFoundException;
import com.example.petadopterproject.exception.custom.PetHasRequestsException;
import com.example.petadopterproject.mapper.AdopterMapper;
import com.example.petadopterproject.model.Adopter;
import com.example.petadopterproject.model.Pet;
import com.example.petadopterproject.repository.AdopterRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdopterService {

    private final AdopterRepository adopterRepository;
    private final AdopterMapper adopterMapper;

    public AdopterService(AdopterRepository adopterRepository, AdopterMapper adopterMapper) {
        this.adopterRepository = adopterRepository;
        this.adopterMapper = adopterMapper;
    }

    @Transactional
    public AdopterResponse createAdopter(AdopterRequest adopterRequest) {
        Adopter adopter = adopterMapper.toEntity(adopterRequest);
        adopterRepository.save(adopter);
        return adopterMapper.toDto(adopter);
    }

    @Transactional
    public AdopterResponse updateAdopter(Long id, AdopterRequest adopterRequest) {
        Adopter adopterId = findAdopterId(id);
        adopterMapper.updateAdopterFromRequest(adopterRequest, adopterId);
        adopterRepository.save(adopterId);
        return adopterMapper.toDto(adopterId);
    }

    public void deleteAdopter(Long id) {
        Adopter adopterId =  findAdopterId(id);
        if (!adopterId.getAdoptionRequests().isEmpty()){
            throw new AdopterHasRequestsException("Adopter already exists");
        }
        adopterRepository.delete(adopterId);
    }

    @Transactional(readOnly = true)
    public AdopterResponse findAdopterById(Long id) {
        Adopter adopterId = findAdopterId(id);
        return adopterMapper.toDto(adopterId);
    }

    @Transactional(readOnly = true)
    public List<AdopterResponse> findAllAdopters(){
        return adopterRepository.findAll()
                .stream()
                .map(adopterMapper::toDto)
                .collect(Collectors.toList());
    }

    private Adopter findAdopterId(Long id){
        return adopterRepository.findById(id)
                .orElseThrow(() -> new AdopterNotFoundException("Adopter not found"));
    }
}
