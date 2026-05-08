package com.example.gestionpharmacie.repository;

import com.example.gestionpharmacie.entity.Pharmacie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PharmacieRepository extends JpaRepository<Pharmacie, Long> {

    Optional<Pharmacie> findByNomAndLocalite(String nom, String localite);

}