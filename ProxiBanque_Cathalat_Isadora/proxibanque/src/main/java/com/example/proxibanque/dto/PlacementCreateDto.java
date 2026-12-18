package com.example.proxibanque.dto;

import com.example.proxibanque.entity.Bourse;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record PlacementCreateDto(
        @NotNull(message = "La bourse est obligatoire (PARIS, NEW_YORK, TOKYO)")
        Bourse bourse,
        @NotNull(message = "Le montant est obligatoire")
        @Positive(message = "Le montant doit être positif")
        BigDecimal montant) {
}
