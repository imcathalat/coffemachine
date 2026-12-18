package com.example.proxibanque.controller;

import com.example.proxibanque.dto.VirementCreateDto;
import com.example.proxibanque.dto.VirementDto;
import com.example.proxibanque.service.VirementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("virements")
@RequiredArgsConstructor
public class VirementController {

    private final VirementService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    VirementDto virement(@RequestBody @Valid VirementCreateDto dto) {
        return service.effectuerVirement(dto);
    }

    @GetMapping
    List<VirementDto> virements() {
        return service.allVirements();
    }
}
