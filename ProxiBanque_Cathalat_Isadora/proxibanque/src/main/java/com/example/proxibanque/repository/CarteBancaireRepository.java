package com.example.proxibanque.repository;

import com.example.proxibanque.entity.CarteBancaire;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarteBancaireRepository extends JpaRepository<CarteBancaire, Long> {
}
