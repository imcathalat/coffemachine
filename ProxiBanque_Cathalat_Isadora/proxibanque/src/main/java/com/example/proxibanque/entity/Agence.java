package com.example.proxibanque.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Agence {

    @Id
    @GeneratedValue
    private Long id;

    @Pattern(regexp = "^[A-Za-z0-9]{5}$", message = "Le numéro d'agence doit contenir 5 caractères alphanumériques")
    @Column(unique = true, nullable = false, length = 5)
    private String numero;

    private LocalDate dateCreation;

    @OneToOne(cascade = CascadeType.ALL)
    private Gerant gerant;

    @OneToMany(mappedBy = "agence", cascade = CascadeType.ALL)
    private List<Conseiller> conseillers = new ArrayList<>();

    public Agence(String numero, LocalDate dateCreation) {
        this.numero = numero;
        this.dateCreation = dateCreation;
    }
}
