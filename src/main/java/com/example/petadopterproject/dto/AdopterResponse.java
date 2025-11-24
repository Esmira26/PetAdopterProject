package com.example.petadopterproject.dto;

import lombok.Data;

import java.util.List;

@Data
public class AdopterResponse {

    private Long id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String address;
    private List<AdoptionRequestResponse> adoptionRequests;
}
