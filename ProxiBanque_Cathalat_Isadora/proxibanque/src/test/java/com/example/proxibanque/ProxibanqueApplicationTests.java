package com.example.proxibanque;

import com.example.proxibanque.entity.CarteBancaire;
import com.example.proxibanque.repository.CarteBancaireRepository;
import com.example.proxibanque.repository.CompteRepository;
import com.example.proxibanque.service.ClientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class ProxibanqueApplicationTests {

    @Autowired
    ClientService clientService;
    @Autowired
    CompteRepository compteRepository;
    @Autowired
    CarteBancaireRepository carteRepository;

    @Test
    void contextLoads() {
    }

    @Test
    void suppressionClientSupprimeComptesEtDesactiveCartes() {
        clientService.delete(1L);

        assertTrue(compteRepository.findByNumeroCompte("10000000001").isEmpty());
        assertTrue(compteRepository.findByNumeroCompte("20000000001").isEmpty());

        CarteBancaire carte = carteRepository.findAll().stream()
                .filter(c -> c.getNumero().equals("4970000000000001"))
                .findFirst().orElseThrow();
        assertFalse(carte.isActive());
        assertNull(carte.getClient());
    }
}
