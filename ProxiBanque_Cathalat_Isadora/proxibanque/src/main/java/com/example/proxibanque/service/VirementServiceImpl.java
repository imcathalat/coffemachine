package com.example.proxibanque.service;

import com.example.proxibanque.dto.VirementCreateDto;
import com.example.proxibanque.dto.VirementDto;
import com.example.proxibanque.entity.Compte;
import com.example.proxibanque.entity.Virement;
import com.example.proxibanque.exception.RessourceIntrouvableException;
import com.example.proxibanque.exception.VirementInvalideException;
import com.example.proxibanque.mapper.VirementMapper;
import com.example.proxibanque.repository.CompteRepository;
import com.example.proxibanque.repository.VirementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VirementServiceImpl implements VirementService {

    private final CompteRepository compteRepository;
    private final VirementRepository virementRepository;
    private final VirementMapper mapper;

    /**
     * Virement compte à compte : le débit et le crédit sont faits dans la même transaction.
     * Si le débit échoue (solde + découvert insuffisant), rien n'est enregistré.
     */
    @Override
    @Transactional
    public VirementDto effectuerVirement(VirementCreateDto dto) {
        if (dto.compteDebiteur().equals(dto.compteCrediteur())) {
            throw new VirementInvalideException("Les comptes débiteur et créditeur doivent être différents");
        }

        Compte debiteur = findCompte(dto.compteDebiteur());
        Compte crediteur = findCompte(dto.compteCrediteur());

        debiteur.debiter(dto.montant());
        crediteur.crediter(dto.montant());

        Virement virement = new Virement(debiteur.getNumeroCompte(), crediteur.getNumeroCompte(), dto.montant());
        return mapper.toDto(virementRepository.save(virement));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VirementDto> allVirements() {
        return virementRepository.findAll().stream().map(mapper::toDto).toList();
    }

    private Compte findCompte(String numero) {
        return compteRepository.findByNumeroCompte(numero)
                .orElseThrow(() -> new RessourceIntrouvableException("Compte " + numero + " introuvable"));
    }
}
