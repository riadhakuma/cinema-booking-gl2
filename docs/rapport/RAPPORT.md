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

**Problème :** Une salle de cinéma est structurée hiérarchiquement (*Salle → Zones → Rangées → Sièges*). On souhaite afficher le plan, compter les places totales/disponibles et rechercher un siège de manière uniforme, qu'on manipule un siège isolé ou toute une zone.

**Solution (Variante « sécurité » du cours) :**
- **`ElementSalle`** *(Composant)* : interface commune définissant `getNom()`, `afficher(String indentation)`, `compterDisponibles()`, `compterTotal()` et `rechercherSiege(String code)`.
- **`Siege`** *(Feuille)* : représente un siège individuel (`code`, `reserve`). Gère `reserver()` (lève `IllegalStateException` si déjà réservé) et `liberer()`.
- **`ZoneSalle`** *(Composite)* : contient une liste d'`ElementSalle` et délègue récursivement chaque opération à ses enfants. Les méthodes `ajouter()` et `retirer()` ne sont déclarées que dans `ZoneSalle` (variante sécurité, évitant de violer LSP).
- **`Film`** *(Entité métier, `modele.entites`)* : encapsule `id`, `titre`, `genre`, `dureeMinutes` (> 0) et `synopsis`.

```mermaid
classDiagram
    class ElementSalle {
        <<interface>>
        +getNom() String
        +afficher(indentation : String) void
        +compterDisponibles() int
        +compterTotal() int
        +rechercherSiege(code : String) Siege
    }
    class Siege {
        -code : String
        -reserve : boolean
        +reserver() void
        +liberer() void
        +isReserve() boolean
    }
    class ZoneSalle {
        -nom : String
        -elements : List~ElementSalle~
        +ajouter(e : ElementSalle) void
        +retirer(e : ElementSalle) void
        +getElements() List~ElementSalle~
    }
    ElementSalle <|.. Siege
    ElementSalle <|.. ZoneSalle
    ZoneSalle o--> ElementSalle
```

**Liens SOLID & GRASP :** Principe Ouvert/Fermé (**OCP**), **Polymorphisme** et **Forte cohésion** (GRASP).

### 3.2 Patron Stratégie (`modele.strategie`)

**Problème :** Le prix d'un billet dépend du tarif choisi par le client (Normal, Étudiant, VIP, Enfant). Coder ces variantes avec des blocs `if/else` ou `switch` dans `Reservation` ou `ControleurReservation` créerait un couplage fort et obligerait à modifier le code existant à chaque nouveau tarif.

**Solution (Patron Stratégie & entité `Client`) :**
- **`StrategieTarif`** *(Stratégie)* : interface déclarant `calculerPrix(double prixBase)` et `getNomTarif()`, et assurant la validation `prixBase >= 0` (`IllegalArgumentException` si négatif).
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

**Problème :** À chaque réservation ou annulation de places sur une séance, les vues concernées (`VueSalle` pour rafraîchir le plan et `AfficheurNotification` pour notifier l'utilisateur) doivent réagir automatiquement, sans que la classe métier `Seance` ne dépende directement des classes d'affichage.

**Solution (Patron Observateur & entités cœur `Seance`, `Reservation`, `Billet`) :**
- **`Observateur`** *(Observateur)* : interface déclarant `mettreAJour(Sujet sujet, String message)`.
- **`Sujet`** *(Sujet abstrait)* : maintient la liste des observateurs abonnés (`ajouterObservateur` sans doublon ni `null`, `retirerObservateur`, `notifierObservateurs`).
- **`Seance`** *(Sujet concret, `extends Sujet`)* : gère une arborescence `ZoneSalle` propre à la séance (RG3). Elle assure la réservation atomique (`reserverSieges`, RG1 & RG2) et la libération (`libererSieges`), puis notifie automatiquement les observateurs.
- **`Reservation`** *(Entité métier)* : associe un `Client`, une `Seance`, une liste de `Siege` et une `StrategieTarif`. Elle calcule le montant par polymorphisme (`calculerMontant`, RG4), génère les billets (`genererBillets`) et gère l'annulation protégée (`annuler`, RG6).
- **`Billet`** *(Entité métier)* : encapsule `codeBillet`, `reservation`, `siege` et `prixFinal`, et fournit `formaterBillet()` pour un affichage console propre.

```mermaid
classDiagram
    class Observateur {
        <<interface>>
        +mettreAJour(sujet : Sujet, message : String) void
    }
    class Sujet {
        <<abstract>>
        -observateurs : List~Observateur~
        +ajouterObservateur(o : Observateur) void
        +retirerObservateur(o : Observateur) void
        #notifierObservateurs(message : String) void
    }
    class Seance {
        -id : String
        -film : Film
        -horaire : LocalDateTime
        -salle : ZoneSalle
        -prixBase : double
        +getPlacesDisponibles() int
        +getCapaciteTotale() int
        +trouverSiege(code : String) Siege
        +reserverSieges(codes : List~String~) List~Siege~
        +libererSieges(sieges : List~Siege~) void
    }
    class Reservation {
        -id : String
        -client : Client
        -seance : Seance
        -sieges : List~Siege~
        -strategieTarif : StrategieTarif
        -statut : Statut
        +calculerMontant() double
        +genererBillets() List~Billet~
        +annuler() void
    }
    class Billet {
        -codeBillet : String
        -reservation : Reservation
        -siege : Siege
        -prixFinal : double
        +formaterBillet() String
    }

    Sujet o--> Observateur
    Sujet <|-- Seance
    Reservation --> Seance
    Reservation "1" --> "*" Billet
    Billet --> Reservation
```

**Justification SOLID & GRASP :**
- **Faible couplage & DIP :** `Seance` ne connaît que l'interface `Observateur`, jamais les vues concrètes (`VueSalle`, `AfficheurNotification`).
- **OCP (Principe Ouvert/Fermé) :** Ajouter un nouvel observateur (ex. journalisation ou envoi d'e-mail) se fait sans modifier `Seance` ni `Sujet`.
- **SRP & Forte cohésion :** `Seance` gère l'état de la projection et les notifications, `Reservation` orchestre le cycle de vie d'une réservation, et `Billet` s'occupe de la représentation du ticket.

### 3.4 Patron Singleton (`modele.singleton`) & Contrôleurs GRASP/MVC

**Problème :** L'application nécessite un point d'accès unique et centralisé pour gérer les données (Films, Clients, Séances, Réservations) afin de garantir la cohérence et l'unicité des informations. Par ailleurs, pour respecter le modèle MVC, la logique de coordination doit être isolée des vues.

**Solution :**
- **`GestionnaireCinema` (Singleton) :** 
    - Garantit une instance unique via un constructeur `private` et une méthode `getInstance()`.
    - Centralise le stockage et assure l'intégrité : vérification de non-nullité et d'unicité des identifiants (ID) avant ajout.
    - Expose les données de manière sécurisée via `Collections.unmodifiableList`.
- **Contrôleurs (`ControleurCinema`, `ControleurReservation`) :**
    - Agissent comme **Contrôleurs GRASP** en recevant les événements du système depuis la vue.
    - **`ControleurCinema`** s'occupe de la navigation et de la consultation du catalogue.
    - **`ControleurReservation`** pilote le cycle de vie d'une réservation : validation des entités, calcul via le patron Stratégie, et stockage via le Singleton. Ils ne contiennent aucun code lié à l'interface utilisateur (pas de `Scanner` ni de `System.out`).

```mermaid
classDiagram
    class GestionnaireCinema {
        -instance : GestionnaireCinema$
        -films : List~Film~
        -clients : List~Client~
        -seances : List~Seance~
        -reservations : List~Reservation~
        -GestionnaireCinema()
        +getInstance() GestionnaireCinema$
        +ajouterFilm(f : Film) void
        +rechercherFilmParId(id : String) Film
        +getFilms() List~Film~
    }
    class ControleurCinema {
        -gestionnaire : GestionnaireCinema
        +listerFilms() List~Film~
        +listerSeancesParFilm(filmId : String) List~Seance~
    }
    class ControleurReservation {
        -gestionnaire : GestionnaireCinema
        +creerReservation(clientId, seanceId, sieges, strategie) Reservation
        +annulerReservation(id : String) void
    }
    ControleurCinema --> GestionnaireCinema
    ControleurReservation --> GestionnaireCinema
```

**Justification SOLID & GRASP :**
- **Singleton :** Garantit qu'il n'y a qu'un seul "vrai" état du système en mémoire.
- **Contrôleur (GRASP) :** Sépare la logique de présentation de la logique métier, facilitant la maintenance et l'évolution (ex. passage d'une vue console à une vue graphique).
- **Forte Cohésion :** Le `GestionnaireCinema` ne s'occupe que du stockage, tandis que les contrôleurs ne s'occupent que de la coordination.

### 3.5 Diagramme de classes global & Diagramme de séquence
<!-- TODO (Membres 4 & 5) : Insérer docs/uml/diagramme_classes.png et docs/uml/diagramme_sequence_reservation.png -->

## 4. Code source documenté & Scénarios de test
<!-- TODO (Équipe) : Extraits clés commentés + captures d'exécution console -->
