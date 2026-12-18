package com.example.proxibanque.dto;

import com.example.proxibanque.entity.TypeClient;

import java.util.List;

public record ClientDto(
        Long id,
        String nom,
        String prenom,
        String adresse,
        String codePostal,
        String ville,
        String telephone,
        TypeClient type,
        Long conseillerId,
        CompteDto compteCourant,
        CompteDto compteEpargne,
        List<CarteDto> cartes) {
}
