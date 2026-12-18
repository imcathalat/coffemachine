package com.example.proxibanque.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record VirementCreateDto(
        @NotBlank(message = "Le compte débiteur est obligatoire")
        String compteDebiteur,
        @NotBlank(message = "Le compte créditeur est obligatoire")
        String compteCrediteur,
        @NotNull(message = "Le montant est obligatoire")
        @Positive(message = "Le montant doit être positif")
        BigDecimal montant) {
}
