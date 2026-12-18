package com.example.proxibanque.dto;

import com.example.proxibanque.entity.TypeClient;
import jakarta.validation.constraints.Pattern;

public record ClientUpdateDto(
        String nom,
        String prenom,
        String adresse,
        @Pattern(regexp = "^\\d{5}$", message = "Le code postal doit contenir 5 chiffres")
        String codePostal,
        String ville,
        @Pattern(regexp = "^\\+?\\d{10,15}$", message = "Numéro de téléphone invalide")
        String telephone,
        TypeClient type) {
}
