package com.example.proxibanque.dto;

import com.example.proxibanque.entity.TypeCarte;
import jakarta.validation.constraints.NotNull;

public record CarteCreateDto(
        @NotNull(message = "Le type de carte est obligatoire")
        TypeCarte type) {
}
