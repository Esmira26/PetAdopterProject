package com.example.petadopterproject.repository;

import com.example.petadopterproject.model.Adopter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdopterRepository extends JpaRepository<Adopter,Long> {
}
