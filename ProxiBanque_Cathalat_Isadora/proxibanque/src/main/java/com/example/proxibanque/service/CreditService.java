package com.example.proxibanque.service;

import com.example.proxibanque.dto.SimulationCreditDto;
import com.example.proxibanque.dto.SimulationResultatDto;

public interface CreditService {

    SimulationResultatDto simuler(SimulationCreditDto dto);
}
