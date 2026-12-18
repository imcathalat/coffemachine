package com.example.proxibanque.service;

import com.example.proxibanque.dto.VirementCreateDto;
import com.example.proxibanque.dto.VirementDto;

import java.util.List;

public interface VirementService {

    VirementDto effectuerVirement(VirementCreateDto dto);
    List<VirementDto> allVirements();
}
