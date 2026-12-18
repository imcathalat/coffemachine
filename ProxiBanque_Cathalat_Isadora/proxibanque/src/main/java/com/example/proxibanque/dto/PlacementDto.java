package com.example.proxibanque.dto;

import com.example.proxibanque.entity.Bourse;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PlacementDto(Long id, Bourse bourse, BigDecimal montant, LocalDate datePlacement) {
}
