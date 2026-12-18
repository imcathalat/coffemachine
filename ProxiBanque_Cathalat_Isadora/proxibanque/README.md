# ProxiBanqueSI API

Système d'information de la banque ProxiBanque (Spring Boot, JPA/H2, MapStruct, Lombok).

## Auteure

|            |                  |
| ---------- | ---------------- |
| **Nom**    | Isadora Cathalat |
| **École**  | EPITA            |
| **Classe** | APPING2          |
| **Groupe** | D1               |
| **Année**  | 2026/2027        |

## Lancement

```bash
./mvnw spring-boot:run   # API sur http://localhost:8080
./mvnw test
```

Console H2 : `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:mem:proxibanque`, user `sa`).

La modélisation UML se trouve dans [`docs/UML.md`](docs/UML.md).

## Architecture

```
controller  →  service (interface + Impl)  →  repository  →  entity
     ↑               ↓
    dto  ←—————  mapper (MapStruct)
```

Les erreurs métier sont des exceptions converties en `ProblemDetail` par `ControllerExceptionHandler`
(404 introuvable, 409 conflit, 403 client non fortuné, 422 validation / règle métier).

## Données de démonstration

| Id | Élément | Détail |
|---|---|---|
| 1 | Agence `PB001` | gérant Sophie Martin, conseiller Paul Durand (id 1) |
| 1 | Alice Dupont | particulier — courant `10000000001` (2 500 €), épargne `20000000001` (10 000 €) |
| 2 | Edmond Rothschild | particulier **fortuné** — courant `10000000002` (50 000 €), épargne `20000000002` (600 000 €) |
| 3 | ACME SARL | entreprise — courant `10000000003` (−60 000 €, détecté par l'audit) |

## Endpoints

| Méthode | URL | Description |
|---|---|---|
| POST | `/clients` | Créer un client (max. 10 par conseiller) |
| GET | `/clients` · `/clients/{id}` | Lire |
| PATCH | `/clients/{id}` | Modifier |
| DELETE | `/clients/{id}` | Supprimer (comptes supprimés, cartes désactivées) |
| POST | `/clients/{id}/comptes/courant` · `/comptes/epargne` | Ouvrir un compte `{"soldeInitial": 100}` |
| POST | `/clients/{id}/cartes` | Émettre une carte `{"type": "VISA_ELECTRON" \| "VISA_PREMIER"}` |
| POST | `/virements` | Virement `{"compteDebiteur", "compteCrediteur", "montant"}` |
| GET | `/virements` | Historique des virements |
| GET | `/clients/{id}/patrimoine` | Avoir total et placements |
| POST | `/clients/{id}/placements` | Placement `{"bourse": "PARIS" \| "NEW_YORK" \| "TOKYO", "montant"}` (clients > 500 000 €) |
| POST | `/credits/simulation` | Simulation `{"type": "CONSOMMATION" \| "IMMOBILIER", "montant", "dureeMois"}` |
| GET | `/agences/{id}/audit` | Audit (particulier ≤ −5 000 €, entreprise ≤ −50 000 €) |

## Règles métier

- Compte courant : découvert autorisé de 1 000 € ; compte épargne : taux 3 %, jamais négatif.
- Un virement débite et crédite dans une seule transaction (rollback si le solde est insuffisant).
- Crédit : taux fixes 5 % (consommation) et 3,5 % (immobilier), mensualité `C·t / (1 − (1+t)^−n)`.
