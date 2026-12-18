package com.example.proxibanque.service;

import com.example.proxibanque.dto.AnomalieDto;
import com.example.proxibanque.dto.AuditDto;
import com.example.proxibanque.entity.Agence;
import com.example.proxibanque.entity.Client;
import com.example.proxibanque.entity.Compte;
import com.example.proxibanque.exception.RessourceIntrouvableException;
import com.example.proxibanque.repository.AgenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuditServiceImpl implements AuditService {

    private final AgenceRepository agenceRepository;

    /**
     * Analyse les comptes de chaque client de l'agence : aucun compte particulier ne doit être
     * débiteur de plus de 5 000 €, aucun compte entreprise de plus de 50 000 €.
     */
    @Override
    @Transactional(readOnly = true)
    public AuditDto auditer(Long agenceId) {
        Agence agence = agenceRepository.findById(agenceId)
                .orElseThrow(() -> new RessourceIntrouvableException("Agence " + agenceId + " introuvable"));

        List<AnomalieDto> anomalies = new ArrayList<>();
        int comptesAnalyses = 0;

        for (Client client : agence.getConseillers().stream().flatMap(c -> c.getClients().stream()).toList()) {
            for (Compte compte : client.comptes()) {
                comptesAnalyses++;
                if (compte.getSolde().compareTo(client.getType().getSeuilAudit().negate()) < 0) {
                    anomalies.add(new AnomalieDto(
                            client.getId(),
                            client.getNom() + " " + client.getPrenom(),
                            client.getType(),
                            compte.getNumeroCompte(),
                            compte.getSolde(),
                            client.getType().getSeuilAudit().negate()));
                }
            }
        }

        return new AuditDto(agence.getNumero(), LocalDate.now(), comptesAnalyses, anomalies.isEmpty(), anomalies);
    }
}
