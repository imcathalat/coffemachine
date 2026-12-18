package com.example.proxibanque.entity;

import jakarta.persistence.Entity;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
public class Gerant extends Employe {

    public Gerant(String nom, String prenom) {
        super(nom, prenom);
    }
}
