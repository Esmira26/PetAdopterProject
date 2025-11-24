package com.example.petadopterproject.dto;

import com.example.petadopterproject.enums.AdoptionEnum;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class AdopterRequest {
    @NotBlank(message = "FullName is not blank")
    @Size(min = 5, max = 50, message = "FullName must be 3 and 20")
    private String fullName;

    @Email(message = "Email must be true")
    private String email;

    @Positive(message = "PhoneNumber must be positive")
    private String phoneNumber;

    @NotBlank(message = "Adress is not blank")
    private String address;
}
