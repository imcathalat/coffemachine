package com.example.proxibanque.service;

import com.example.proxibanque.dto.PatrimoineDto;
import com.example.proxibanque.dto.PlacementCreateDto;
import com.example.proxibanque.dto.PlacementDto;
import com.example.proxibanque.entity.Client;
import com.example.proxibanque.entity.CompteEpargne;
import com.example.proxibanque.entity.Placement;
import com.example.proxibanque.exception.ClientNonFortuneException;
import com.example.proxibanque.exception.RessourceIntrouvableException;
import com.example.proxibanque.mapper.PlacementMapper;
import com.example.proxibanque.repository.ClientRepository;
import com.example.proxibanque.repository.PlacementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PatrimoineServiceImpl implements PatrimoineService {

    private final ClientRepository clientRepository;
    private final PlacementRepository placementRepository;
    private final PlacementMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public PatrimoineDto patrimoine(Long clientId) {
        Client client = findClient(clientId);
        return new PatrimoineDto(
                client.getId(),
                client.avoirTotal(),
                client.estFortune(),
                client.getPlacements().stream().map(mapper::toDto).toList());
    }

    /**
     * Placement en bourse (Paris, New-York, Tokyo), réservé aux clients fortunés (> 500 000 €).
     * Le montant est prélevé sur le compte épargne du client.
     */
    @Override
    @Transactional
    public PlacementDto placer(Long clientId, PlacementCreateDto dto) {
        Client client = findClient(clientId);

        if (!client.estFortune()) {
            throw new ClientNonFortuneException(
                    "La gestion de patrimoine est réservée aux clients dont l'avoir dépasse " + Client.SEUIL_FORTUNE + " €");
        }

        CompteEpargne epargne = client.getCompteEpargne();
        if (epargne == null) {
            throw new RessourceIntrouvableException("Le client " + clientId + " n'a pas de compte épargne");
        }
        epargne.debiter(dto.montant());

        Placement placement = placementRepository.save(new Placement(dto.bourse(), dto.montant(), client));
        client.getPlacements().add(placement);
        return mapper.toDto(placement);
    }

    private Client findClient(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Client " + id + " introuvable"));
    }
}
