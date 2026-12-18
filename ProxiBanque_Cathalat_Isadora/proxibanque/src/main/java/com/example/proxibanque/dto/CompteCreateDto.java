package com.example.proxibanque.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record CompteCreateDto(
        @NotNull(message = "Le solde initial est obligatoire")
        @PositiveOrZero(message = "Le solde initial ne peut pas être négatif")
        BigDecimal soldeInitial) {
}
