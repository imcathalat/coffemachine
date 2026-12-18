package com.example.proxibanque.config;

import com.example.proxibanque.entity.*;
import com.example.proxibanque.repository.AgenceRepository;
import com.example.proxibanque.repository.CarteBancaireRepository;
import com.example.proxibanque.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Données de démonstration chargées au démarrage (base H2 en mémoire). */
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final AgenceRepository agenceRepository;
    private final ClientRepository clientRepository;
    private final CarteBancaireRepository carteRepository;

    @Override
    @Transactional
    public void run(String... args) {
        Agence agence = new Agence("PB001", LocalDate.of(2020, 1, 15));
        agence.setGerant(new Gerant("Martin", "Sophie"));
        Conseiller conseiller = new Conseiller("Durand", "Paul", agence);
        agence.getConseillers().add(conseiller);
        agenceRepository.save(agence);

        Client alice = client("Dupont", "Alice", TypeClient.PARTICULIER, conseiller);
        alice.setCompteCourant(new CompteCourant("10000000001", new BigDecimal("2500")));
        alice.setCompteEpargne(new CompteEpargne("20000000001", new BigDecimal("10000")));
        clientRepository.save(alice);
        carteRepository.save(new CarteBancaire("4970000000000001", TypeCarte.VISA_ELECTRON, alice));

        Client riche = client("Rothschild", "Edmond", TypeClient.PARTICULIER, conseiller);
        riche.setCompteCourant(new CompteCourant("10000000002", new BigDecimal("50000")));
        riche.setCompteEpargne(new CompteEpargne("20000000002", new BigDecimal("600000")));
        clientRepository.save(riche);
        carteRepository.save(new CarteBancaire("4970000000000002", TypeCarte.VISA_PREMIER, riche));

        Client entreprise = client("ACME SARL", "-", TypeClient.ENTREPRISE, conseiller);
        entreprise.setCompteCourant(new CompteCourant("10000000003", new BigDecimal("-60000")));
        clientRepository.save(entreprise);
    }

    private static Client client(String nom, String prenom, TypeClient type, Conseiller conseiller) {
        Client client = new Client();
        client.setNom(nom);
        client.setPrenom(prenom);
        client.setAdresse("1 rue de la Paix");
        client.setCodePostal("75002");
        client.setVille("Paris");
        client.setTelephone("0102030405");
        client.setType(type);
        client.setConseiller(conseiller);
        conseiller.getClients().add(client);
        return client;
    }
}
