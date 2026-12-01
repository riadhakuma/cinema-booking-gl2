# Mini-Projet GL2 — Système de Réservation de Places de Cinéma

**Module :** Génie Logiciel 2 (Principes de conception de logiciels) — L3 ISIL B (USTHB, 2026–2027)  
**Enseignants :** R. Aberbour & Mr. Essid  
**Langage & Outils :** Java (Eclipse IDE), UML (Astah UML)  
**Date limite :** 31/12/2026

---

## 1. Structure des Dossiers et Packages

```mermaid
flowchart TD
    Root["cinema-booking-gl2/"] --> Src["src/ (Code Source Java)"]
    Root --> Docs["docs/ (Livrables)"]
    Root --> Config["Configuration Eclipse & Git<br/>(.project, .classpath, .gitignore)"]

    Src --> App["app/<br/>Application.java"]
    Src --> Modele["modele/ (Données & Logique Métier)"]
    Src --> Vue["vue/ (Affichage & Notifications)"]
    Src --> Ctrl["controleur/ (Coordination MVC)"]

    Modele --> Entites["entites/<br/>Film, Seance, Client,<br/>Reservation, Billet"]
    Modele --> Sing["singleton/<br/>GestionnaireCinema"]
    Modele --> Strat["strategie/<br/>StrategieTarif, TarifNormal,<br/>TarifEtudiant, TarifVIP, TarifEnfant"]
    Modele --> Comp["composite/<br/>ElementSalle, Siege, ZoneSalle"]
    Modele --> Obs["observateur/<br/>Sujet, Observateur"]

    Vue --> VFiles["VueConsole.java<br/>VueSalle.java<br/>AfficheurNotification.java"]
    Ctrl --> CFiles["ControleurCinema.java<br/>ControleurReservation.java"]

    Docs --> Uml["uml/<br/>Diagrammes Astah (.asta / PNG)"]
    Docs --> Rapport["rapport/<br/>RAPPORT.md"]
```

---

## 2. Architecture MVC (Flux d'exécution)

Le projet sépare strictement les responsabilités selon le modèle **Modèle – Vue – Contrôleur (MVC)** et les principes **GRASP / SOLID** :

```mermaid
flowchart LR
    User(["Utilisateur"]) -->|"1. Action (choix film, siège, tarif)"| Vue["Vue<br/>VueConsole / VueSalle"]
    Vue -->|"2. Transmet l'action"| Ctrl["Contrôleur<br/>ControleurCinema<br/>ControleurReservation"]
    Ctrl -->|"3. Met à jour / interroge"| Modele["Modèle<br/>GestionnaireCinema<br/>Seance, Reservation, ZoneSalle"]
    Modele -.->|"4. Notifie automatiquement<br/>(Patron Observateur)"| Vue
    Vue -->|"5. Affiche le résultat"| User
```

---

## 3. Vue d'ensemble des 4 Patrons de Conception

```mermaid
classDiagram
    %% Patron 01 : Singleton
    class GestionnaireCinema {
        -instance : GestionnaireCinema$
        -GestionnaireCinema()
        +getInstance() GestionnaireCinema$
    }

    %% Patron 02 : Stratégie
    class Reservation {
        -strategie : StrategieTarif
        +calculerMontant() double
    }
    class StrategieTarif {
        <<interface>>
        +calculerPrix(prixBase : double) double
    }
    class TarifNormal
    class TarifEtudiant
    class TarifVIP
    class TarifEnfant

    Reservation --> StrategieTarif
    StrategieTarif <|.. TarifNormal
    StrategieTarif <|.. TarifEtudiant
    StrategieTarif <|.. TarifVIP
    StrategieTarif <|.. TarifEnfant

    %% Patron 03 : Composite
    class ElementSalle {
        <<interface>>
        +afficher() void
    }
    class Siege
    class ZoneSalle {
        -elements : List~ElementSalle~
        +ajouter(e : ElementSalle) void
        +retirer(e : ElementSalle) void
    }

    ElementSalle <|.. Siege
    ElementSalle <|.. ZoneSalle
    ZoneSalle o--> ElementSalle

    %% Patron 04 : Observateur
    class Sujet {
        <<abstract>>
        -observateurs : List~Observateur~
        +ajouterObservateur(o : Observateur) void
        +retirerObservateur(o : Observateur) void
        #notifierObservateurs() void
    }
    class Observateur {
        <<interface>>
        +mettreAJour() void
    }
    class Seance
    class VueSalle
    class AfficheurNotification

    Sujet --> Observateur
    Sujet <|-- Seance
    Observateur <|.. VueSalle
    Observateur <|.. AfficheurNotification
```

### Résumé des patrons (Référence Cours & TPs)

| Patron | Catégorie | Package | Rôle dans le projet Cinéma | Référence Cours / TP |
| :--- | :--- | :--- | :--- | :--- |
| **Singleton** | Création | `modele.singleton` | `GestionnaireCinema` garantit une instance unique pour gérer les films, salles, séances et réservations. | Cours Ch.3 (`ConnexionBD`), TP03 (`LiasseVierge`) |
| **Stratégie** | Comportement | `modele.strategie` | `StrategieTarif` et ses classes concrètes calculent le prix d'un billet sans `if/else` (OCP & DIP). | Cours Ch.3 (`StrategieRemise`), TP02 Ex.2, TP04 |
| **Composite** | Structure | `modele.composite` | `ElementSalle`, `Siege` (Feuille) et `ZoneSalle` (Composite) traitent un siège ou une zone/salle de la même façon. | Cours Ch.3 (`ElementFichier`, `Fichier`, `Dossier`) |
| **Observateur** | Comportement | `modele.observateur` | `Seance` (`Sujet`) notifie automatiquement `VueSalle` et `AfficheurNotification` (`Observateur`) à chaque réservation/annulation. | Cours Ch.3 (`Sujet`, `Observateur`, `StationMeteo`) |

---

## 4. Importer le projet dans Eclipse

1. Cloner le dépôt :
   ```bash
   git clone <url-du-repo>
   ```
2. Dans **Eclipse** : `File` → `Import...` → `General` → `Existing Projects into Workspace`.
3. Sélectionner le dossier `cinema-booking-gl2` et cliquer sur **Finish**.

---

## 5. Livrables attendus (`docs/`)

- `docs/rapport/RAPPORT.md` :
  1. Présentation de l'application
  2. Spécification des besoins fonctionnels
  3. Diagramme de classes illustrant MVC + les 4 patrons
  4. Code source documenté
- `docs/uml/` : Fichiers Astah UML (`.asta`) et images exportées.
