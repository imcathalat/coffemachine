package com.example.proxibanque.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record VirementDto(
        Long id,
        String compteDebiteur,
        String compteCrediteur,
        BigDecimal montant,
        LocalDateTime date) {
}
