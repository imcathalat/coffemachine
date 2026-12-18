package com.example.proxibanque.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CompteDto(String numeroCompte, BigDecimal solde, LocalDate dateOuverture) {
}
