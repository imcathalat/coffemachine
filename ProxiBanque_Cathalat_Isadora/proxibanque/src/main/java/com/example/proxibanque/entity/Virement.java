package com.example.proxibanque.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Virement {

    @Id
    @GeneratedValue
    private Long id;
    private String compteDebiteur;
    private String compteCrediteur;
    private BigDecimal montant;
    private LocalDateTime date = LocalDateTime.now();

    public Virement(String compteDebiteur, String compteCrediteur, BigDecimal montant) {
        this.compteDebiteur = compteDebiteur;
        this.compteCrediteur = compteCrediteur;
        this.montant = montant;
    }
}
