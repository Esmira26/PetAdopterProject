package com.example.petadopterproject.controller;

import com.example.petadopterproject.dto.AdopterRequest;
import com.example.petadopterproject.dto.AdopterResponse;
import com.example.petadopterproject.service.AdopterService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/adopters")
public class AdopterController {

    @Autowired
    private AdopterService adopterService;

    @PostMapping
    public ResponseEntity<AdopterResponse> createAdopter(@Valid @RequestBody AdopterRequest adopterRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(adopterService.createAdopter(adopterRequest));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdopterResponse> updateAdopter(@Valid @RequestBody AdopterRequest adopterRequest, @PathVariable Long id){
        return ResponseEntity.ok(adopterService.updateAdopter(id,adopterRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAdopter(@PathVariable Long id){
        adopterService.deleteAdopter(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdopterResponse> findAdopterById(@PathVariable Long id){
        return ResponseEntity.ok(adopterService.findAdopterById(id));
    }

    @GetMapping
    public ResponseEntity<List<AdopterResponse>> findAllAdopters(){
        return ResponseEntity.ok(adopterService.findAllAdopters());
    }
}
