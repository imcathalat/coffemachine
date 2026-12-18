# ProxiBanqueSI — Modélisation UML

## 1. Diagramme de cas d'utilisation

```mermaid
flowchart LR
    conseiller([👤 Conseiller clientèle])
    gerant([👤 Gérant d'agence])

    subgraph ProxiBanqueSI
        UC1((Créer un client))
        UC2((Modifier un client))
        UC3((Lire un client))
        UC4((Supprimer un client))
        UC5((Ouvrir un compte))
        UC6((Émettre une carte))
        UC7((Virement compte à compte))
        UC8((Simuler un crédit conso / immo))
        UC9((Gestion de patrimoine))
        UC10((Auditer une agence))
        UC11((Vérifier client fortuné > 500 000 €))
        UC12((Désactiver les cartes))
    end

    conseiller --> UC1 & UC2 & UC3 & UC4 & UC5 & UC6 & UC7 & UC8 & UC9
    gerant --> UC10
    UC9 -. include .-> UC11
    UC4 -. include .-> UC12
```

| Acteur | Cas d'utilisation |
|---|---|
| Conseiller clientèle | CRUD client, ouverture de compte, émission de carte, virement, simulation de crédit, gestion de patrimoine (clients fortunés uniquement) |
| Gérant | Audit de son agence (le gérant est aussi responsable des conseillers) |

## 2. Diagramme de classes (domaine)

```mermaid
classDiagram
    direction LR

    class Agence {
        -Long id
        -String numero  «5 car. alphanumériques»
        -LocalDate dateCreation
    }

    class Employe {
        <<abstract>>
        -Long id
        -String nom
        -String prenom
    }
    class Gerant
    class Conseiller {
        +int MAX_CLIENTS = 10$
        +boolean peutAjouterClient()
    }
    Employe <|-- Gerant
    Employe <|-- Conseiller

    class Client {
        -Long id
        -String nom
        -String prenom
        -String adresse
        -String codePostal
        -String ville
        -String telephone
        -TypeClient type
        +BigDecimal avoirTotal()
        +boolean estFortune()
    }

    class Compte {
        <<abstract>>
        -Long id
        -String numeroCompte
        -BigDecimal solde
        -LocalDate dateOuverture
        +void crediter(BigDecimal)
        +void debiter(BigDecimal)
        +boolean peutDebiter(BigDecimal)*
    }
    class CompteCourant {
        -BigDecimal decouvertAutorise = 1000
    }
    class CompteEpargne {
        -BigDecimal tauxRemuneration = 0.03
    }
    Compte <|-- CompteCourant
    Compte <|-- CompteEpargne

    class CarteBancaire {
        -Long id
        -String numero
        -TypeCarte type
        -boolean active
        +void desactiver()
    }

    class Placement {
        -Long id
        -Bourse bourse
        -BigDecimal montant
        -LocalDate datePlacement
    }

    class Virement {
        -Long id
        -String compteDebiteur
        -String compteCrediteur
        -BigDecimal montant
        -LocalDateTime date
    }

    class TypeClient {
        <<enumeration>>
        PARTICULIER
        ENTREPRISE
    }
    class TypeCarte {
        <<enumeration>>
        VISA_ELECTRON
        VISA_PREMIER
    }
    class Bourse {
        <<enumeration>>
        PARIS
        NEW_YORK
        TOKYO
    }

    Agence "1" -- "1" Gerant : dirigée par
    Agence "1" -- "*" Conseiller : emploie
    Conseiller "1" -- "0..10" Client : gère
    Client "1" *-- "0..1" CompteCourant : possède
    Client "1" *-- "0..1" CompteEpargne : possède
    Client "0..1" o-- "*" CarteBancaire : détient
    Client "1" *-- "*" Placement : patrimoine
    Client --> TypeClient
    CarteBancaire --> TypeCarte
    Placement --> Bourse
```

**Notes :**
- **Composition** (`*--`) Client → Comptes / Placements : la suppression d'un client supprime ses comptes.
- **Agrégation** (`o--`) Client → Cartes : à la suppression du client, la carte n'est **pas** supprimée mais **désactivée** (historique conservé).
- `Virement` garde les numéros de comptes (et non des références) pour que l'historique survive à la suppression d'un client.

## 3. Diagramme de classes (couches applicatives)

```mermaid
classDiagram
    direction TB
    class ClientController
    class VirementController
    class PatrimoineController
    class CreditController
    class AuditController

    class ClientService { <<interface>> }
    class VirementService { <<interface>> }
    class PatrimoineService { <<interface>> }
    class CreditService { <<interface>> }
    class AuditService { <<interface>> }

    ClientController --> ClientService
    VirementController --> VirementService
    PatrimoineController --> PatrimoineService
    CreditController --> CreditService
    AuditController --> AuditService

    ClientService <|.. ClientServiceImpl
    VirementService <|.. VirementServiceImpl
    PatrimoineService <|.. PatrimoineServiceImpl
    CreditService <|.. CreditServiceImpl
    AuditService <|.. AuditServiceImpl

    ClientServiceImpl --> ClientRepository
    ClientServiceImpl --> ClientMapper
    VirementServiceImpl --> CompteRepository
    VirementServiceImpl --> VirementRepository
    PatrimoineServiceImpl --> ClientRepository
    PatrimoineServiceImpl --> PlacementRepository
    AuditServiceImpl --> AgenceRepository
```

## 4. Diagramme de séquence — Virement compte à compte

```mermaid
sequenceDiagram
    actor C as Conseiller
    participant Ctrl as VirementController
    participant S as VirementServiceImpl
    participant R as CompteRepository
    participant D as Compte débiteur
    participant Cr as Compte créditeur
    participant VR as VirementRepository

    C->>Ctrl: POST /virements {debiteur, crediteur, montant}
    Ctrl->>S: effectuerVirement(dto)
    Note over S: @Transactional
    S->>R: findByNumeroCompte(debiteur)
    S->>R: findByNumeroCompte(crediteur)
    alt compte introuvable / même compte / montant ≤ 0
        S-->>Ctrl: exception métier
        Ctrl-->>C: 404 / 422 ProblemDetail
    else
        S->>D: debiter(montant)
        alt solde + découvert insuffisant
            D-->>S: SoldeInsuffisantException
            S-->>Ctrl: rollback
            Ctrl-->>C: 422 ProblemDetail
        else
            S->>Cr: crediter(montant)
            S->>VR: save(virement)
            S-->>Ctrl: VirementDto
            Ctrl-->>C: 201 Created
        end
    end
```

## 5. Diagramme de séquence — Gestion de patrimoine

```mermaid
sequenceDiagram
    actor C as Conseiller
    participant Ctrl as PatrimoineController
    participant S as PatrimoineServiceImpl
    participant Cl as Client
    participant PR as PlacementRepository

    C->>Ctrl: POST /clients/{id}/placements {bourse, montant}
    Ctrl->>S: placer(clientId, dto)
    S->>Cl: estFortune()  (avoirTotal > 500 000 €)
    alt client non fortuné
        S-->>Ctrl: ClientNonFortuneException
        Ctrl-->>C: 403 ProblemDetail
    else
        S->>Cl: compteEpargne.debiter(montant)
        S->>PR: save(placement)
        S-->>Ctrl: PlacementDto
        Ctrl-->>C: 201 Created
    end
```
