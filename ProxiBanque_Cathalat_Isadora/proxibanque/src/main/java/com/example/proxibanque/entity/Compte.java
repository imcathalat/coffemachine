package com.example.proxibanque.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "type_compte")
@Getter
@Setter
@NoArgsConstructor
public abstract class Compte {

    @Id
    @GeneratedValue
    private Long id;

    @Column(unique = true, nullable = false)
    private String numeroCompte;

    private BigDecimal solde = BigDecimal.ZERO;

    private LocalDate dateOuverture = LocalDate.now();

    protected Compte(String numeroCompte, BigDecimal solde) {
        this.numeroCompte = numeroCompte;
        this.solde = solde;
    }

    /** Chaque type de compte définit sa propre limite de débit. */
    public abstract boolean peutDebiter(BigDecimal montant);

    public void crediter(BigDecimal montant) {
        solde = solde.add(montant);
    }

    public void debiter(BigDecimal montant) {
        solde = solde.subtract(montant);
    }
}
