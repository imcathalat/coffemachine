package com.example.proxibanque.dto;

import java.math.BigDecimal;
import java.util.List;

public record PatrimoineDto(Long clientId, BigDecimal avoirTotal, boolean fortune, List<PlacementDto> placements) {
}
