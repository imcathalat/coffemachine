package com.example.proxibanque.controller;

import com.example.proxibanque.dto.SimulationCreditDto;
import com.example.proxibanque.dto.SimulationResultatDto;
import com.example.proxibanque.service.CreditService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("credits")
@RequiredArgsConstructor
public class CreditController {

    private final CreditService service;

    @PostMapping("simulation")
    SimulationResultatDto simuler(@RequestBody @Valid SimulationCreditDto dto) {
        return service.simuler(dto);
    }
}
