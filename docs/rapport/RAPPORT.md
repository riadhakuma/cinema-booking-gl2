# Rapport Mini-Projet GL2 — Système de Réservation de Places de Cinéma

**Section :** L3 ISIL B — USTHB (2026/2027)  
**Module :** Génie Logiciel 2 (Principes de conception de logiciels)  
**Enseignants :** R. Aberbour & Mr. Essid  
**Équipe (5 membres) :**
- **Membre 1 :** Riadh — Patron Composite & `Film`
- **Membre 2 :** Moncef — Patron Stratégie & `Client`
- **Membre 3 :** Moh — Patron Observateur & Cœur métier (`Seance`, `Reservation`, `Billet`)
- **Membre 4 :** Youcef — Patron Singleton (`GestionnaireCinema`) & Contrôleurs MVC
- **Membre 5 :** Sifou — Vues Console MVC, Observateurs Console, `Application` & Intégration finale

---

## 1. Présentation de l'application
<!-- TODO (Membre 5) : Contexte, objectifs, périmètre fonctionnel, choix techniques (Java, Eclipse, MVC) -->

## 2. Spécification des besoins fonctionnels
<!-- TODO (Équipe — synthétisé depuis SPEC.md) : Acteurs, cas d'utilisation, règles de gestion -->

## 3. Architecture MVC, Principes SOLID/GRASP et 4 Patrons de Conception
<!-- Insérer les diagrammes Astah UML exportés depuis docs/uml/ -->

### 3.1 Patron Composite (`modele.composite`)
<!-- TODO (Membre 1) -->

### 3.2 Patron Stratégie (`modele.strategie`)

**Problème :** Le prix d'un billet dépend du tarif choisi par le client (Normal, Étudiant, VIP, Enfant). Coder ces variantes avec des blocs `if/else` ou `switch` dans `Reservation` ou `ControleurReservation` créerait un couplage fort et obligerait à modifier le code existant à chaque nouveau tarif.

**Solution (Patron Stratégie & entité `Client`) :**
- **`StrategieTarif`** *(Stratégie)* : interface déclarant `calculerPrix(double prixBase)` et `getNomTarif()`, et assurant la validation `prixBase >= 0` (`IllegalArgumentException` si négatif ou non fini).
- **Stratégies concrètes (`modele.strategie`) :**
  - `TarifNormal` : `prixBase * 1.00` — `"Normal"` (ex. `1000 DA → 1000 DA`)
  - `TarifEtudiant` : `prixBase * 0.75` — `"Étudiant (-25%)"` (ex. `1000 DA → 750 DA`)
  - `TarifVIP` : `prixBase * 1.40` — `"VIP (+40%)"` (ex. `1000 DA → 1400 DA`)
  - `TarifEnfant` : `prixBase * 0.60` — `"Enfant (-40%)"` (ex. `1000 DA → 600 DA`)
- **`Client`** *(Entité métier, `modele.entites`)* : encapsule `id`, `nom`, `email` (validés non vides) et `telephone`, avec getters et `toString()`.

```mermaid
classDiagram
    class Reservation {
        -strategieTarif : StrategieTarif
        -client : Client
        +calculerMontant() double
        +setStrategieTarif(strategie : StrategieTarif) void
    }
    class StrategieTarif {
        <<interface>>
        +calculerPrix(prixBase : double) double
        +getNomTarif() String
    }
    class TarifNormal {
        +calculerPrix(prixBase : double) double
        +getNomTarif() String
    }
    class TarifEtudiant {
        +calculerPrix(prixBase : double) double
        +getNomTarif() String
    }
    class TarifVIP {
        +calculerPrix(prixBase : double) double
        +getNomTarif() String
    }
    class TarifEnfant {
        +calculerPrix(prixBase : double) double
        +getNomTarif() String
    }
    class Client {
        -id : String
        -nom : String
        -email : String
        -telephone : String
        +Client(id : String, nom : String, email : String, telephone : String)
        +getId() String
        +getNom() String
        +getEmail() String
        +getTelephone() String
        +toString() String
    }

    Reservation --> StrategieTarif
    Reservation --> Client
    StrategieTarif <|.. TarifNormal
    StrategieTarif <|.. TarifEtudiant
    StrategieTarif <|.. TarifVIP
    StrategieTarif <|.. TarifEnfant
```

**Justification SOLID & GRASP :**
- **OCP (Principe Ouvert/Fermé) :** `Reservation` et `ControleurReservation` sont *fermés à la modification* et *ouverts à l'extension* : ajouter un tarif (ex. `TarifSenior`) nécessite uniquement une nouvelle classe implémentant `StrategieTarif`, sans toucher au code existant (aucun `if/else` de tarification).
- **DIP (Inversion des dépendances) :** `Reservation` (module de niveau supérieur) dépend uniquement de l'abstraction `StrategieTarif`, jamais des classes concrètes (`TarifVIP`, `TarifEtudiant`, etc.).
- **SRP & LSP :** Chaque stratégie encapsule une unique règle de calcul (responsabilité unique) et respecte le contrat de `StrategieTarif` (substituable sans effet de bord).
- **GRASP :** **Polymorphisme** (résolution dynamique de `calculerPrix`), **Faible couplage** et **Forte cohésion** entre le calcul tarifaire, l'entité `Client` et la réservation.

### 3.3 Patron Observateur (`modele.observateur`)
<!-- TODO (Membre 3) -->

### 3.4 Patron Singleton (`modele.singleton`) & Contrôleurs GRASP/MVC
<!-- TODO (Membre 4) -->

### 3.5 Diagramme de classes global & Diagramme de séquence
<!-- TODO (Membres 4 & 5) : Insérer docs/uml/diagramme_classes.png et docs/uml/diagramme_sequence_reservation.png -->

## 4. Code source documenté & Scénarios de test
<!-- TODO (Équipe) : Extraits clés commentés + captures d'exécution console -->
