package com.example.proxibanque.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@DiscriminatorValue("COURANT")
@Getter
@Setter
@NoArgsConstructor
public class CompteCourant extends Compte {

    private BigDecimal decouvertAutorise = new BigDecimal("1000");

    public CompteCourant(String numeroCompte, BigDecimal solde) {
        super(numeroCompte, solde);
    }

    @Override
    public boolean peutDebiter(BigDecimal montant) {
        return getSolde().subtract(montant).compareTo(decouvertAutorise.negate()) >= 0;
    }
}
