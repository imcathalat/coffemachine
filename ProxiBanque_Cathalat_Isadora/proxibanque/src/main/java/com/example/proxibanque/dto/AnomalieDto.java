package com.example.proxibanque.dto;

import com.example.proxibanque.entity.TypeClient;

import java.math.BigDecimal;

public record AnomalieDto(
        Long clientId,
        String client,
        TypeClient typeClient,
        String numeroCompte,
        BigDecimal solde,
        BigDecimal seuil) {
}
