package com.example.proxibanque.dto;

import java.math.BigDecimal;

public record SimulationResultatDto(
        TypeCredit type,
        BigDecimal montant,
        int dureeMois,
        BigDecimal tauxAnnuel,
        BigDecimal mensualite,
        BigDecimal coutTotal) {
}
