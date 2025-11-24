package com.example.petadopterproject.controller;

import com.example.petadopterproject.dto.PetRequest;
import com.example.petadopterproject.dto.PetResponse;
import com.example.petadopterproject.service.PetService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pets")
public class PetController {

    @Autowired
    private PetService petService;

    @PostMapping
    public ResponseEntity<PetResponse> createPet(@Valid @RequestBody PetRequest petRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(petService.createPet(petRequest));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PetResponse> updatePet(@Valid @RequestBody PetRequest petRequest, @PathVariable Long id){
        return ResponseEntity.ok(petService.updatePet(id,petRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePet(@PathVariable Long id){
        petService.deletePet(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PetResponse> findPetById(@PathVariable Long id){
        return ResponseEntity.ok(petService.findPetById(id));
    }

    @GetMapping
    public ResponseEntity<List<PetResponse>> findAllPets(){
        return ResponseEntity.ok(petService.findAllPets());
    }
}
