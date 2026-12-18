package com.example.proxibanque.dto;

import com.example.proxibanque.entity.TypeClient;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record ClientCreateDto(
        @NotBlank(message = "Le nom est obligatoire")
        String nom,
        @NotBlank(message = "Le prénom est obligatoire")
        String prenom,
        @NotBlank(message = "L'adresse est obligatoire")
        String adresse,
        @Pattern(regexp = "^\\d{5}$", message = "Le code postal doit contenir 5 chiffres")
        @NotBlank(message = "Le code postal est obligatoire")
        String codePostal,
        @NotBlank(message = "La ville est obligatoire")
        String ville,
        @Pattern(regexp = "^\\+?\\d{10,15}$", message = "Numéro de téléphone invalide")
        @NotBlank(message = "Le téléphone est obligatoire")
        String telephone,
        @NotNull(message = "Le type de client est obligatoire")
        TypeClient type,
        @NotNull(message = "Le conseiller est obligatoire")
        Long conseillerId) {
}
