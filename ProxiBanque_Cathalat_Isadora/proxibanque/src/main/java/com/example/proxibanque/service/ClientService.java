package com.example.proxibanque.service;

import com.example.proxibanque.dto.*;

import java.util.List;

public interface ClientService {

    List<ClientDto> allClients();
    ClientDto oneClient(Long id);
    ClientDto create(ClientCreateDto dto);
    ClientDto update(Long id, ClientUpdateDto dto);
    void delete(Long id);

    ClientDto ouvrirCompteCourant(Long clientId, CompteCreateDto dto);
    ClientDto ouvrirCompteEpargne(Long clientId, CompteCreateDto dto);
    ClientDto emettreCarte(Long clientId, CarteCreateDto dto);
}
