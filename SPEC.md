# SPEC.md — Spécification Technique & Fonctionnelle

**Projet :** Système de Réservation de Places de Cinéma (`cinema-booking-gl2`)  
**Module :** Génie Logiciel 2 — Principes de conception de logiciels (L3 ISIL B, USTHB, 2026–2027)  
**Enseignants :** R. Aberbour & Mr. Essid  
**Stack :** Java SE (JDK 17+ / 21), Eclipse IDE, Astah UML, Git  
**Équipe :** 5 membres  
**Date limite de remise :** 31/12/2026  

---

## 1. Présentation & Objectifs

L'application est un **système de réservation de places de cinéma** en mode console Java démontrant la maîtrise de :
1. L'architecture **MVC (Modèle – Vue – Contrôleur)** avec séparation stricte des responsabilités.
2. Les principes **SOLID** (SRP, OCP, LSP, ISP, DIP) et **GRASP** (Expert en information, Contrôleur, Faible couplage, Forte cohésion, Polymorphisme).
3. **4 Patrons de Conception GoF** intégrés de manière cohérente :
   - **Singleton** (`modele.singleton.GestionnaireCinema`)
   - **Stratégie** (`modele.strategie.StrategieTarif` et ses 4 variantes)
   - **Composite** (`modele.composite.ElementSalle`, `Siege`, `ZoneSalle`)
   - **Observateur** (`modele.observateur.Sujet`, `Observateur`, `Seance`, `VueSalle`, `AfficheurNotification`)

> **Portée :** Application **100% ligne de commande (console pure Java, sans interface graphique Swing/JavaFX)**, bibliothèque standard uniquement, aucune base de données ni dépendance externe. Les données initiales (films, salles hiérarchiques, séances, clients) sont chargées en mémoire au démarrage dans `Application.java`.

---

## 2. Spécification des Besoins Fonctionnels

### 2.1 Cas d'utilisation (Use Cases)

| ID | Cas d'utilisation | Description |
| :--- | :--- | :--- |
| **UC1** | Consulter les films | Afficher la liste des films à l'affiche (id, titre, genre, durée, synopsis). |
| **UC2** | Consulter les séances | Lister les séances disponibles (toutes ou filtrées par film) avec horaire, salle, prix de base et nombre de places restantes. |
| **UC3** | Afficher le plan d'une salle | Visualiser l'arborescence hiérarchique d'une salle (Zones → Rangées → Sièges `[L]` libre / `[X]` réservé) via le patron Composite. |
| **UC4** | Réserver une ou plusieurs places | Choisir une séance, sélectionner un ou plusieurs sièges libres par code (ex. `A1`, `V2`), choisir une stratégie tarifaire (Normal, Étudiant, VIP, Enfant), calculer le montant et confirmer la réservation. |
| **UC5** | Générer et afficher les billets | Générer un `Billet` formaté par siège réservé (code unique, client, film, horaire, siège, tarif appliqué, prix final). |
| **UC6** | Notifications & rafraîchissement auto | À chaque réservation ou annulation, la `Seance` notifie automatiquement `AfficheurNotification` (confirmation) et `VueSalle` (plan et places restantes mis à jour). |
| **UC7** | Annuler une réservation | Annuler une réservation existante par son ID : libère tous ses sièges, passe son statut à `ANNULEE` et déclenche la notification des observateurs. |
| **UC8** | Consulter l'historique des réservations | Afficher les réservations d'un client (ou toutes les réservations) avec statut (`CONFIRMEE` / `ANNULEE`), sièges et montant total. |

### 2.2 Règles de gestion

- **RG1 (Unicité du siège) :** Un siège déjà réservé pour une séance ne peut pas être réservé à nouveau. Toute tentative doit lever une exception claire (`IllegalStateException`) ou retourner un échec géré proprement sans corrompre l'état.
- **RG2 (Atomicité d'une réservation multi-sièges) :** Si un client demande plusieurs sièges (ex. `A1, A2`) et que l'un d'eux est invalide ou déjà pris, **aucun** siège n'est réservé.
- **RG3 (Isolation des salles entre séances) :** Deux séances projetées dans la même salle physique ne partagent **pas** le même état de réservation des sièges (chaque `Seance` possède sa propre instance d'arbre `ZoneSalle`).
- **RG4 (Calcul tarifaire sans `if/else`) :** Le calcul du prix passe exclusivement par le polymorphisme de `StrategieTarif` (respect strict de OCP & DIP).
- **RG5 (Grille tarifaire par défaut) :**
  - `TarifNormal` : `prixBase * 1.00` (100%)
  - `TarifEtudiant` : `prixBase * 0.75` (-25%)
  - `TarifVIP` : `prixBase * 1.40` (+40%)
  - `TarifEnfant` : `prixBase * 0.60` (-40%)
- **RG6 (Annulation idempotente / protégée) :** On ne peut pas annuler une réservation déjà annulée.
- **RG7 (Instance unique) :** Tous les accès au catalogue (films, salles, séances, clients, réservations) passent par `GestionnaireCinema.getInstance()`.

---

## 3. Architecture MVC & Règles de Dépendances

```text
app (Application)
 └── instancie & câble ──▶ vue (VueConsole, VueSalle, AfficheurNotification)
                       ──▶ controleur (ControleurCinema, ControleurReservation)
                       ──▶ modele (entites, singleton, composite, strategie, observateur)
```

### Matrice des dépendances autorisées
- **`modele.*`** : Ne dépend **jamais** de `vue.*`, `controleur.*` ou `app.*`. Aucun `Scanner` ni logique de menu dans le modèle.
- **`controleur.*`** : Dépend uniquement de `modele.*`. Ne fait **aucun** `System.out.println` ni lecture clavier (retourne des objets / listes / résultats à la Vue).
- **`vue.*`** : Appelle `controleur.*` pour les actions et lit `modele.*` pour l'affichage (ou reçoit les notifications via `Observateur`). Ne modifie **jamais** directement l'état interne du modèle.
- **`app.Application`** : Point d'entrée unique qui initialise le jeu de données, câble les contrôleurs/vues/observateurs et lance `VueConsole`.

---

## 4. Contrats Techniques Détaillés (22 Fichiers)

> **Important :** Les signatures ci-dessous constituent le **contrat d'interface** entre les 5 membres de l'équipe. Ne pas renommer une méthode publique définie ici sans accord de toute l'équipe.

### 4.1 Package `modele.composite` (Patron Composite — Membre 1)

#### `ElementSalle` (interface)
```java
public interface ElementSalle {
    String getNom();
    void afficher(String indentation);
    int compterDisponibles();
    int compterTotal();
    Siege rechercherSiege(String code);
}
```

#### `Siege implements ElementSalle` (Feuille)
- **Attributs :**
  - `private final String code;` (ex. `"A1"`, `"V3"`)
  - `private boolean reserve;` (par défaut `false`)
- **Constructeur :** `public Siege(String code)`
- **Méthodes spécifiques :**
  - `public String getCode()`
  - `public boolean isReserve()`
  - `public void reserver()` → lève `IllegalStateException` si déjà réservé
  - `public void liberer()` → remet `reserve = false`
- **Implémentation `ElementSalle` :**
  - `getNom()` → retourne `code`
  - `afficher(String indentation)` → affiche `indentation + "[" + code + (reserve ? ":X" : ":L") + "]"` (ou format lisible équivalent)
  - `compterDisponibles()` → `reserve ? 0 : 1`
  - `compterTotal()` → `1`
  - `rechercherSiege(String code)` → retourne `this` si `this.code.equalsIgnoreCase(code)`, sinon `null`

#### `ZoneSalle implements ElementSalle` (Composite)
- **Attributs :**
  - `private final String nom;` (ex. `"Salle 1"`, `"Zone VIP"`, `"Rangée A"`)
  - `private final List<ElementSalle> elements = new ArrayList<>();`
- **Constructeur :** `public ZoneSalle(String nom)`
- **Méthodes spécifiques :**
  - `public void ajouter(ElementSalle element)` (rejette `null`)
  - `public void retirer(ElementSalle element)`
  - `public List<ElementSalle> getElements()` (retourne une vue non modifiable)
- **Implémentation `ElementSalle` :**
  - `getNom()` → retourne `nom`
  - `afficher(String indentation)` → affiche `indentation + nom + " (" + compterDisponibles() + "/" + compterTotal() + " libres)"` puis délègue `e.afficher(indentation + "  ")` sur chaque enfant
  - `compterDisponibles()` → somme récursive sur `elements`
  - `compterTotal()` → somme récursive sur `elements`
  - `rechercherSiege(String code)` → recherche récursive, retourne le premier `Siege` trouvé ou `null`

---

### 4.2 Package `modele.strategie` (Patron Stratégie — Membre 2)

#### `StrategieTarif` (interface)
```java
public interface StrategieTarif {
    double calculerPrix(double prixBase);
    String getNomTarif();
}
```
- **Règle :** Si `prixBase < 0`, lever `IllegalArgumentException`.

#### Implémentations concrètes
- `TarifNormal` : `calculerPrix(prixBase)` → `prixBase` ; `getNomTarif()` → `"Normal"`
- `TarifEtudiant` : `calculerPrix(prixBase)` → `prixBase * 0.75` ; `getNomTarif()` → `"Étudiant (-25%)"`
- `TarifVIP` : `calculerPrix(prixBase)` → `prixBase * 1.40` ; `getNomTarif()` → `"VIP (+40%)"`
- `TarifEnfant` : `calculerPrix(prixBase)` → `prixBase * 0.60` ; `getNomTarif()` → `"Enfant (-40%)"`

---

### 4.3 Package `modele.observateur` (Patron Observateur — Membre 3)

#### `Observateur` (interface)
```java
public interface Observateur {
    void mettreAJour(Sujet sujet, String message);
}
```

#### `Sujet` (classe abstraite)
- **Attribut :** `private final List<Observateur> observateurs = new ArrayList<>();`
- **Méthodes :**
  - `public void ajouterObservateur(Observateur observateur)` (ignore si `null` ou déjà présent)
  - `public void retirerObservateur(Observateur observateur)`
  - `protected void notifierObservateurs(String message)` → appelle `obs.mettreAJour(this, message)` pour chaque observateur

---

### 4.4 Package `modele.entites` (Entités Métier — Membres 1, 2, 3)

#### `Film` (Membre 1)
- **Attributs :** `id (String)`, `titre (String)`, `genre (String)`, `dureeMinutes (int)`, `synopsis (String)`
- **Constructeur :** `public Film(String id, String titre, String genre, int dureeMinutes, String synopsis)`
- **Méthodes :** getters pour chaque attribut + `toString()` lisible.

#### `Client` (Membre 2)
- **Attributs :** `id (String)`, `nom (String)`, `email (String)`, `telephone (String)`
- **Constructeur :** `public Client(String id, String nom, String email, String telephone)`
- **Méthodes :** getters + `toString()` lisible. Validation basique (nom et email non vides).

#### `Seance extends Sujet` (Membre 3)
- **Attributs :** `id (String)`, `film (Film)`, `horaire (LocalDateTime)`, `salle (ZoneSalle)`, `prixBase (double)`
- **Constructeur :** `public Seance(String id, Film film, LocalDateTime horaire, ZoneSalle salle, double prixBase)`
- **Méthodes :**
  - Getters (`getId()`, `getFilm()`, `getHoraire()`, `getSalle()`, `getPrixBase()`)
  - `public int getPlacesDisponibles()` → délègue à `salle.compterDisponibles()`
  - `public int getCapaciteTotale()` → délègue à `salle.compterTotal()`
  - `public Siege trouverSiege(String code)` → délègue à `salle.rechercherSiege(code)`
  - `public List<Siege> reserverSieges(List<String> codesSieges)` :
    1. Vérifie d'abord que **tous** les codes existent et sont libres (RG1 & RG2 — atomicité).
    2. Réserve chaque siège.
    3. Appelle `notifierObservateurs("Réservation confirmée pour le(s) siège(s) " + codesSieges + " — Séance " + id)`.
    4. Retourne la liste des `Siege` réservés.
  - `public void libererSieges(List<Siege> sieges)` :
    1. Libère chaque siège.
    2. Appelle `notifierObservateurs("Annulation : siège(s) libéré(s) — Séance " + id)`.

#### `Reservation` (Membre 3)
- **Statut :** `public enum Statut { CONFIRMEE, ANNULEE }` (interne à `Reservation` ou champ `String` constante — l'enum interne est recommandé).
- **Attributs :** `id (String)`, `client (Client)`, `seance (Seance)`, `sieges (List<Siege>)`, `strategieTarif (StrategieTarif)`, `dateReservation (LocalDateTime)`, `statut (Statut)`
- **Constructeur :** `public Reservation(String id, Client client, Seance seance, List<Siege> sieges, StrategieTarif strategieTarif)`
- **Méthodes :**
  - `public double calculerMontant()` → `sieges.size() * strategieTarif.calculerPrix(seance.getPrixBase())`
  - `public void setStrategieTarif(StrategieTarif strategie)` (permet de changer de stratégie dynamiquement)
  - `public List<Billet> genererBillets()` → crée un `Billet` par siège avec `prixUnitaire = strategieTarif.calculerPrix(seance.getPrixBase())`
  - `public void annuler()` → vérifie que `statut != ANNULEE` (RG6), passe à `ANNULEE` et appelle `seance.libererSieges(sieges)`
  - Getters + `toString()`

#### `Billet` (Membre 3)
- **Attributs :** `codeBillet (String)`, `reservation (Reservation)`, `siege (Siege)`, `prixFinal (double)`
- **Constructeur :** `public Billet(String codeBillet, Reservation reservation, Siege siege, double prixFinal)`
- **Méthodes :** getters + `public String formaterBillet()` (retourne un encadré texte propre avec code billet, film, horaire, salle, siège, client, tarif, prix final en DA).

---

### 4.5 Package `modele.singleton` & `controleur` (Membre 4)

#### `GestionnaireCinema` (Patron Singleton)
- **Constructeur privé** + `public static synchronized GestionnaireCinema getInstance()`
- **Collections gérées :** `films`, `seances`, `clients`, `reservations`
- **Méthodes :**
  - `ajouterFilm(Film)`, `getFilms()`, `rechercherFilmParId(String id)`
  - `ajouterSeance(Seance)`, `getSeances()`, `getSeancesParFilm(String filmId)`, `rechercherSeanceParId(String id)`
  - `ajouterClient(Client)`, `getClients()`, `rechercherClientParId(String id)`
  - `enregistrerReservation(Reservation)`, `getReservations()`, `getReservationsParClient(String clientId)`, `rechercherReservationParId(String id)`
  - `genererIdReservation()` (ex. `"RES-001"`, `"RES-002"`, ...)
  - `reinitialiser()` (utile pour les tests unitaires)

#### `ControleurCinema`
- Délègue à `GestionnaireCinema.getInstance()`.
- **Méthodes :**
  - `ajouterFilm(Film)` / `listerFilms()` / `obtenirFilm(String id)`
  - `ajouterSeance(Seance)` / `listerSeances()` / `listerSeancesParFilm(String filmId)` / `obtenirSeance(String id)`
  - `ajouterClient(Client)` / `listerClients()` / `obtenirClient(String id)`

#### `ControleurReservation`
- Délègue à `GestionnaireCinema.getInstance()`, `Seance`, `Reservation`.
- **Méthodes :**
  - `Reservation creerReservation(String clientId, String seanceId, List<String> codesSieges, StrategieTarif strategie)` :
    - Valide l'existence du client, de la séance, de la stratégie et la liste non vide de codes sièges.
    - Appelle `seance.reserverSieges(codesSieges)`.
    - Crée la `Reservation` avec un ID généré par `GestionnaireCinema`.
    - L'enregistre dans `GestionnaireCinema` et la retourne.
  - `List<Billet> genererBillets(Reservation reservation)`
  - `void annulerReservation(String reservationId)`
  - `List<Reservation> listerReservations()`
  - `List<Reservation> listerReservationsClient(String clientId)`

---

### 4.6 Package `vue` & `app` (Membre 5)

#### `VueSalle implements Observateur`
- `mettreAJour(Sujet sujet, String message)` : si `sujet instanceof Seance`, affiche un en-tête de mise à jour du plan de salle et appelle `seance.getSalle().afficher("  ")` + résumé `placesDisponibles / capaciteTotale`.
- Méthode utilitaire `public void afficherPlan(Seance seance)` utilisable directement par `VueConsole` (UC3).

#### `AfficheurNotification implements Observateur`
- `mettreAJour(Sujet sujet, String message)` : affiche une bannière de notification horodatée (`[NOTIFICATION] ...`).

#### `VueConsole`
- Reçoit `ControleurCinema`, `ControleurReservation` et `VueSalle` par injection de constructeur.
- Menu principal en boucle (`Scanner`) proposant :
  1. Lister les films à l'affiche (UC1)
  2. Lister les séances (toutes ou par film) (UC2)
  3. Afficher le plan d'une salle pour une séance (UC3)
  4. Réserver des places & afficher les billets (UC4, UC5, UC6)
  5. Annuler une réservation (UC7, UC6)
  6. Consulter l'historique des réservations (UC8)
  7. Changer de client actif / créer un client
  0. Quitter
- Gestion propre des erreurs de saisie (`InputMismatchException`, `IllegalArgumentException`, `IllegalStateException`) sans jamais faire planter la boucle principale.

#### `Application`
- Méthode utilitaire pour construire des salles hiérarchiques (ex. `Salle 1` = `Zone Standard` (`Rangée A`: A1..A4, `Rangée B`: B1..B4) + `Zone VIP` (`Rangée V`: V1..V3)).
- Charge au moins **3 films**, **3 séances** (avec arbres `ZoneSalle` distincts — RG3), et **2 clients** de démo.
- Attache `VueSalle` et `AfficheurNotification` à chaque `Seance`.
- Lance `vueConsole.demarrer()`.

---

## 5. Répartition du Travail en 5 Membres

La charge est découpée de sorte qu'**aucun fichier Java n'est partagé entre deux membres** (zéro conflit Git sur `src/`). Chaque membre est propriétaire de son module code + sa partie UML + sa section du rapport.

### 5.1 Tableau récapitulatif

| Membre | Périmètre & Patron principal | Fichiers Java (propriété exclusive) | Livrables Docs / UML |
| :--- | :--- | :--- | :--- |
| **Membre 1 — Riadh** ([#1](https://github.com/riadhakuma/cinema-booking-gl2/issues/1)) | **Architecture Salle & Patron Composite** | `modele/composite/ElementSalle.java`<br>`modele/composite/Siege.java`<br>`modele/composite/ZoneSalle.java`<br>`modele/entites/Film.java` | UML : bloc **Composite** + `Film`<br>Rapport : §3.1 Composite |
| **Membre 2 — Moncef** ([#2](https://github.com/riadhakuma/cinema-booking-gl2/issues/2)) | **Tarification & Patron Stratégie** | `modele/strategie/StrategieTarif.java`<br>`modele/strategie/TarifNormal.java`<br>`modele/strategie/TarifEtudiant.java`<br>`modele/strategie/TarifVIP.java`<br>`modele/strategie/TarifEnfant.java`<br>`modele/entites/Client.java` | UML : bloc **Stratégie** + `Client`<br>Rapport : §3.2 Stratégie (OCP/DIP) |
| **Membre 3 — Moh** ([#3](https://github.com/riadhakuma/cinema-booking-gl2/issues/3)) | **Séance, Réservation & Patron Observateur** | `modele/observateur/Observateur.java`<br>`modele/observateur/Sujet.java`<br>`modele/entites/Seance.java`<br>`modele/entites/Reservation.java`<br>`modele/entites/Billet.java` | UML : bloc **Observateur** + entités cœur<br>Rapport : §3.3 Observateur |
| **Membre 4 — Youcef** ([#4](https://github.com/riadhakuma/cinema-booking-gl2/issues/4)) | **Singleton & Contrôleurs MVC** | `modele/singleton/GestionnaireCinema.java`<br>`controleur/ControleurCinema.java`<br>`controleur/ControleurReservation.java` | UML : **Singleton + Contrôleurs** + Diagramme de séquence (réservation)<br>Rapport : §3.4 Singleton & GRASP |
| **Membre 5 — Sifou** ([#5](https://github.com/riadhakuma/cinema-booking-gl2/issues/5)) | **Vues Console MVC, Observateurs Console & Intégration** | `vue/VueConsole.java`<br>`vue/VueSalle.java`<br>`vue/AfficheurNotification.java`<br>`app/Application.java` | UML : **Diagramme de classes global** (`.asta` + PNG) + Cas d'utilisation<br>Rapport : §1, §2, §3.5, §4 & assemblage final |

### 5.2 Fiches individuelles & Critères de "Done"

#### Membre 1 — Composite & `Film`
- [ ] Implémenter `ElementSalle`, `Siege`, `ZoneSalle` (récursivité complète : affichage indenté, comptage libres/total, recherche insensible à la casse).
- [ ] Gérer le cas siège déjà réservé (`IllegalStateException`) dans `Siege.reserver()`.
- [ ] Implémenter `Film` avec validation basique (`dureeMinutes > 0`, titre non vide).
- [ ] Vérifier avec un test local (arborescence Salle → Zone → Rangée → Sièges).
- [ ] Rédiger §3.1 dans `docs/rapport/RAPPORT.md` et fournir sa partie UML.

#### Membre 2 — Stratégie & `Client`
- [ ] Implémenter `StrategieTarif` et les 4 stratégies (`TarifNormal`, `TarifEtudiant`, `TarifVIP`, `TarifEnfant`) selon RG5.
- [ ] Valider `prixBase >= 0` (lever `IllegalArgumentException` sinon).
- [ ] Implémenter `Client` avec validation (nom/email non vides) et `toString()`.
- [ ] Vérifier le calcul des 4 tarifs sur un prix de base (ex. 1000 DA → 1000 / 750 / 1400 / 600).
- [ ] Rédiger §3.2 dans `docs/rapport/RAPPORT.md` (justification OCP & DIP) et fournir sa partie UML.

#### Membre 3 — Observateur, `Seance`, `Reservation`, `Billet`
- [ ] Implémenter `Observateur` et `Sujet` (ajout sans doublon, retrait, notification).
- [ ] Implémenter `Seance extends Sujet` avec réservation atomique (RG1, RG2) et libération notifiant automatiquement les observateurs.
- [ ] Implémenter `Reservation` utilisant `StrategieTarif` (aucun `if/else` sur le type de tarif), `calculerMontant()`, `genererBillets()`, `annuler()` (RG6).
- [ ] Implémenter `Billet` et `formaterBillet()`.
- [ ] Rédiger §3.3 dans `docs/rapport/RAPPORT.md` et fournir sa partie UML.

#### Membre 4 — Singleton & Contrôleurs MVC
- [ ] Implémenter `GestionnaireCinema` (constructeur privé, `getInstance()` thread-safe, gestion films/séances/clients/réservations, génération d'IDs, `reinitialiser()`).
- [ ] Implémenter `ControleurCinema` et `ControleurReservation` sans aucun `System.out.println` ni `Scanner`.
- [ ] Gérer proprement les cas d'erreur (ID introuvable, liste de sièges vide, stratégie nulle).
- [ ] Produire le diagramme de séquence Astah d'une réservation (`docs/uml/`) et rédiger §3.4 dans `docs/rapport/RAPPORT.md`.

#### Membre 5 — Vues MVC, `Application` & Intégration
- [ ] Implémenter `VueSalle` et `AfficheurNotification` (`implements Observateur`).
- [ ] Implémenter `VueConsole` (tous les UC1–UC8, choix de stratégie tarifaire, gestion d'erreurs robuste).
- [ ] Implémenter `Application` (jeu de données riche : 3+ films, 3+ séances avec arbres `ZoneSalle` indépendants, 2+ clients, abonnement des observateurs).
- [ ] Effectuer le test d'intégration bout-en-bout de tous les cas d'utilisation après fusion des branches.
- [ ] Assembler le diagramme de classes global dans Astah (`docs/uml/`) et finaliser `docs/rapport/RAPPORT.md`.

---

## 6. Planning d'Exécution en Parallèle (3 Phases)

Grâce aux squelettes compilables et aux contrats figés dans la section 4, **les 5 membres démarrent simultanément** :

1. **Phase 1 — Fondations (Jours 1–2) :**
   - Membres 1, 2 et 3 implémentent et mergent dans `main` : `composite`, `Film`, `strategie`, `Client`, `observateur`, `Seance`, `Reservation`, `Billet`.
   - En parallèle, Membres 4 et 5 codent leurs classes sur leurs branches contre les signatures de la section 4.
2. **Phase 2 — Coordination & Interface (Jours 3–4) :**
   - Membre 4 rebase sur `main`, finalise et merge `GestionnaireCinema`, `ControleurCinema`, `ControleurReservation`.
   - Membre 5 rebase sur `main`, finalise et merge `VueSalle`, `AfficheurNotification`, `VueConsole`, `Application`.
3. **Phase 3 — Intégration, Tests & Livrables (Jours 5–6) :**
   - Tests bout-en-bout en équipe (voir scénarios section 7).
   - Export des diagrammes Astah UML (`.asta` + `.png`) dans `docs/uml/`.
   - Relecture finale et complétion de `docs/rapport/RAPPORT.md`.

---

## 7. Scénarios de Test d'Acceptation

Avant la remise finale, l'équipe doit valider ces 6 scénarios :
1. **Nominal :** Lister films → choisir une séance → afficher le plan de salle → réserver 2 sièges (`A1`, `A2`) au tarif Étudiant → vérifier la notification automatique + la mise à jour du plan (`[A1:X]`, `[A2:X]`) + le montant (`2 * prixBase * 0.75`) + les 2 billets générés.
2. **Conflit de siège (RG1) :** Tenter de réserver `A1` déjà pris → message d'erreur propre, aucun crash, état intact.
3. **Atomicité multi-sièges (RG2) :** Tenter de réserver `A3, A1` (un libre, un occupé) → refus global, `A3` reste libre.
4. **Annulation (UC7 & RG6) :** Annuler la réservation → `A1` et `A2` redeviennent libres (`[L]`), notification d'annulation + rafraîchissement auto de `VueSalle`. Tenter une seconde annulation → refus propre.
5. **Changement de tarif (Patron Stratégie) :** Réserver avec chacun des 4 tarifs (`Normal`, `Étudiant`, `VIP`, `Enfant`) et vérifier les montants exacts.
6. **Isolation des séances (RG3) :** Réserver `A1` dans la Séance 1 et vérifier que `A1` reste libre dans la Séance 2.
