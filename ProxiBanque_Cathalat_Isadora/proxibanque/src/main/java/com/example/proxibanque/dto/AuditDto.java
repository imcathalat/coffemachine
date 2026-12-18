package com.example.proxibanque.dto;

import java.time.LocalDate;
import java.util.List;

public record AuditDto(
        String agence,
        LocalDate dateAudit,
        int comptesAnalyses,
        boolean conforme,
        List<AnomalieDto> anomalies) {
}
