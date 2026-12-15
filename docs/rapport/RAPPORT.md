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
<!-- TODO (Membre 2) -->

### 3.3 Patron Observateur (`modele.observateur`)
<!-- TODO (Membre 3) -->

### 3.4 Patron Singleton (`modele.singleton`) & Contrôleurs GRASP/MVC
<!-- TODO (Membre 4) -->

### 3.5 Diagramme de classes global & Diagramme de séquence
<!-- TODO (Membres 4 & 5) : Insérer docs/uml/diagramme_classes.png et docs/uml/diagramme_sequence_reservation.png -->

## 4. Code source documenté & Scénarios de test
<!-- TODO (Équipe) : Extraits clés commentés + captures d'exécution console -->
