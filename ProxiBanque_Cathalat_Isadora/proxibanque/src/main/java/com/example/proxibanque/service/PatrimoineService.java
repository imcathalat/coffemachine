package com.example.proxibanque.service;

import com.example.proxibanque.dto.PatrimoineDto;
import com.example.proxibanque.dto.PlacementCreateDto;
import com.example.proxibanque.dto.PlacementDto;

public interface PatrimoineService {

    PatrimoineDto patrimoine(Long clientId);
    PlacementDto placer(Long clientId, PlacementCreateDto dto);
}
