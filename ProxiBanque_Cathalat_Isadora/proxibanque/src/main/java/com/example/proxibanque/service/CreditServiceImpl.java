package com.example.proxibanque.service;

import com.example.proxibanque.dto.SimulationCreditDto;
import com.example.proxibanque.dto.SimulationResultatDto;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

@Service
public class CreditServiceImpl implements CreditService {

    private static final MathContext MC = MathContext.DECIMAL64;

    /**
     * Mensualité d'un prêt à taux fixe : M = C × t / (1 − (1 + t)^−n),
     * avec C le capital, t le taux mensuel et n le nombre de mois.
     */
    @Override
    public SimulationResultatDto simuler(SimulationCreditDto dto) {
        BigDecimal capital = dto.montant();
        int n = dto.dureeMois();
        BigDecimal tauxMensuel = dto.type().getTauxAnnuel().divide(BigDecimal.valueOf(12), MC);

        BigDecimal facteur = BigDecimal.ONE.add(tauxMensuel).pow(-n, MC);
        BigDecimal mensualite = capital.multiply(tauxMensuel, MC)
                .divide(BigDecimal.ONE.subtract(facteur), MC)
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal coutTotal = mensualite.multiply(BigDecimal.valueOf(n)).subtract(capital)
                .setScale(2, RoundingMode.HALF_UP);

        return new SimulationResultatDto(dto.type(), capital, n, dto.type().getTauxAnnuel(), mensualite, coutTotal);
    }
}
