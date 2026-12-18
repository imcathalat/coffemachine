package com.example.proxibanque.dto;

import java.math.BigDecimal;

public enum TypeCredit {
    CONSOMMATION(new BigDecimal("0.05")),
    IMMOBILIER(new BigDecimal("0.035"));

    private final BigDecimal tauxAnnuel;

    TypeCredit(BigDecimal tauxAnnuel) {
        this.tauxAnnuel = tauxAnnuel;
    }

    public BigDecimal getTauxAnnuel() {
        return tauxAnnuel;
    }
}
