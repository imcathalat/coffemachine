package com.example.proxibanque.entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@MappedSuperclass
@Getter
@Setter
@NoArgsConstructor
public abstract class Employe {

    @Id
    @GeneratedValue
    private Long id;
    private String nom;
    private String prenom;

    protected Employe(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
    }
}
