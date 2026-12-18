package com.example.proxibanque.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record SimulationCreditDto(
        @NotNull(message = "Le type de crédit est obligatoire (CONSOMMATION, IMMOBILIER)")
        TypeCredit type,
        @NotNull(message = "Le montant est obligatoire")
        @Positive(message = "Le montant doit être positif")
        BigDecimal montant,
        @NotNull(message = "La durée est obligatoire")
        @Positive(message = "La durée doit être positive")
        @Max(value = 360, message = "La durée maximale est de 360 mois")
        Integer dureeMois) {
}
