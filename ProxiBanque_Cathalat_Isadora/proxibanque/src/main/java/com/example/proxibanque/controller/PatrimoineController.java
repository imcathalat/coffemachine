package com.example.proxibanque.controller;

import com.example.proxibanque.dto.PatrimoineDto;
import com.example.proxibanque.dto.PlacementCreateDto;
import com.example.proxibanque.dto.PlacementDto;
import com.example.proxibanque.service.PatrimoineService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("clients/{clientId}")
@RequiredArgsConstructor
public class PatrimoineController {

    private final PatrimoineService service;

    @GetMapping("patrimoine")
    PatrimoineDto patrimoine(@PathVariable Long clientId) {
        return service.patrimoine(clientId);
    }

    @PostMapping("placements")
    @ResponseStatus(HttpStatus.CREATED)
    PlacementDto placer(@PathVariable Long clientId, @RequestBody @Valid PlacementCreateDto dto) {
        return service.placer(clientId, dto);
    }
}
