package com.example.proxibanque.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Client {

    public static final BigDecimal SEUIL_FORTUNE = new BigDecimal("500000");

    @Id
    @GeneratedValue
    private Long id;
    private String nom;
    private String prenom;
    private String adresse;
    private String codePostal;
    private String ville;
    private String telephone;

    @Enumerated(EnumType.STRING)
    private TypeClient type = TypeClient.PARTICULIER;

    @ManyToOne
    private Conseiller conseiller;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    private CompteCourant compteCourant;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    private CompteEpargne compteEpargne;

    @OneToMany(mappedBy = "client")
    private List<CarteBancaire> cartes = new ArrayList<>();

    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Placement> placements = new ArrayList<>();

    public List<Compte> getComptes() {
        List<Compte> comptes = new ArrayList<>();
        if (compteCourant != null) comptes.add(compteCourant);
        if (compteEpargne != null) comptes.add(compteEpargne);
        return comptes;
    }

    /** Somme des soldes des comptes et des placements. */
    public BigDecimal avoirTotal() {
        BigDecimal total = getComptes().stream()
                .map(Compte::getSolde)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return placements.stream()
                .map(Placement::getMontant)
                .reduce(total, BigDecimal::add);
    }

    public boolean estFortune() {
        return avoirTotal().compareTo(SEUIL_FORTUNE) > 0;
    }
}
