package com.example.proxibanque.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Placement {

    @Id
    @GeneratedValue
    private Long id;

    @Enumerated(EnumType.STRING)
    private Bourse bourse;

    private BigDecimal montant;

    private LocalDate datePlacement = LocalDate.now();

    @ManyToOne
    private Client client;

    public Placement(Bourse bourse, BigDecimal montant, Client client) {
        this.bourse = bourse;
        this.montant = montant;
        this.client = client;
    }
}
