package com.example.proxibanque.service;

import com.example.proxibanque.dto.*;
import com.example.proxibanque.entity.*;
import com.example.proxibanque.exception.CompteDejaExistantException;
import com.example.proxibanque.exception.ConseillerCompletException;
import com.example.proxibanque.exception.RessourceIntrouvableException;
import com.example.proxibanque.mapper.ClientMapper;
import com.example.proxibanque.repository.CarteBancaireRepository;
import com.example.proxibanque.repository.ClientRepository;
import com.example.proxibanque.repository.ConseillerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
@Transactional
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final ClientRepository repository;
    private final ConseillerRepository conseillerRepository;
    private final CarteBancaireRepository carteRepository;
    private final ClientMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public List<ClientDto> allClients() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ClientDto oneClient(Long id) {
        return mapper.toDto(findClient(id));
    }

    @Override
    public ClientDto create(ClientCreateDto dto) {
        Conseiller conseiller = conseillerRepository.findById(dto.conseillerId())
                .orElseThrow(() -> new RessourceIntrouvableException("Conseiller " + dto.conseillerId() + " introuvable"));

        if (!conseiller.peutAjouterClient()) {
            throw new ConseillerCompletException(
                    "Le conseiller " + conseiller.getId() + " gère déjà " + Conseiller.MAX_CLIENTS + " clients");
        }

        Client client = mapper.toEntity(dto);
        client.setConseiller(conseiller);
        conseiller.getClients().add(client);
        return mapper.toDto(repository.save(client));
    }

    @Override
    public ClientDto update(Long id, ClientUpdateDto dto) {
        Client client = findClient(id);
        mapper.updateEntity(client, dto);
        return mapper.toDto(client);
    }

    /**
     * Supprime le client : ses comptes et placements sont supprimés en cascade,
     * ses cartes bancaires sont désactivées (et conservées).
     */
    @Override
    public void delete(Long id) {
        Client client = findClient(id);
        client.getCartes().forEach(CarteBancaire::desactiver);
        client.getCartes().clear();
        client.getConseiller().getClients().remove(client);
        repository.delete(client);
    }

    @Override
    public ClientDto ouvrirCompteCourant(Long clientId, CompteCreateDto dto) {
        Client client = findClient(clientId);
        if (client.getCompteCourant() != null) {
            throw new CompteDejaExistantException("Le client " + clientId + " possède déjà un compte courant");
        }
        client.setCompteCourant(new CompteCourant(genererNumero(11), dto.soldeInitial()));
        return mapper.toDto(client);
    }

    @Override
    public ClientDto ouvrirCompteEpargne(Long clientId, CompteCreateDto dto) {
        Client client = findClient(clientId);
        if (client.getCompteEpargne() != null) {
            throw new CompteDejaExistantException("Le client " + clientId + " possède déjà un compte épargne");
        }
        client.setCompteEpargne(new CompteEpargne(genererNumero(11), dto.soldeInitial()));
        return mapper.toDto(client);
    }

    @Override
    public ClientDto emettreCarte(Long clientId, CarteCreateDto dto) {
        Client client = findClient(clientId);
        CarteBancaire carte = carteRepository.save(new CarteBancaire(genererNumero(16), dto.type(), client));
        client.getCartes().add(carte);
        return mapper.toDto(client);
    }

    private Client findClient(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Client " + id + " introuvable"));
    }

    private static String genererNumero(int longueur) {
        StringBuilder sb = new StringBuilder();
        ThreadLocalRandom random = ThreadLocalRandom.current();
        for (int i = 0; i < longueur; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }
}
