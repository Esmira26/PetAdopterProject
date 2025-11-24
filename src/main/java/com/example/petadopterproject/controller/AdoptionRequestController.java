package com.example.petadopterproject.controller;

import com.example.petadopterproject.dto.AdopterRequest;
import com.example.petadopterproject.dto.AdopterResponse;
import com.example.petadopterproject.dto.AdoptionRequestRequest;
import com.example.petadopterproject.dto.AdoptionRequestResponse;
import com.example.petadopterproject.service.AdopterService;
import com.example.petadopterproject.service.AdoptionRequestService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/adoptions")
public class AdoptionRequestController {

    @Autowired
    private AdoptionRequestService adoptionRequestService;

    @PostMapping
    public ResponseEntity<AdoptionRequestResponse> createAdoption(@Valid @RequestBody AdoptionRequestRequest request, @RequestParam Long petId, @RequestParam Long adopterId){
        return ResponseEntity.status(HttpStatus.CREATED).body(adoptionRequestService.createAdoption(petId, adopterId, request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdoptionRequestResponse> updateAdoption(@Valid @RequestBody AdoptionRequestRequest request, @PathVariable Long id, @RequestParam Long newPetId, @RequestParam Long newAdopterId){
        return ResponseEntity.ok(adoptionRequestService.updateAdoption(request, id, newPetId, newAdopterId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAdoption(@PathVariable Long id){
        adoptionRequestService.deleteAdoptionRequest(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdoptionRequestResponse> findAdoptionById(@PathVariable Long id){
        return ResponseEntity.ok(adoptionRequestService.getAdoptionRequestById(id));
    }

    @GetMapping
    public ResponseEntity<List<AdoptionRequestResponse>> findAllAdoptions(){
        return ResponseEntity.ok(adoptionRequestService.getAdoptionRequest());
    }
}
