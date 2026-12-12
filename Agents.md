# Agents.md — Guide Équipe & Agents IA (`cinema-booking-gl2`)

Ce fichier définit les règles d'ingénierie, les limites de propriété par membre et le flux Git que tout **membre de l'équipe (5 personnes)** et tout **agent de codage IA** doit respecter sur ce dépôt.

> **Source de vérité fonctionnelle et technique :** Toujours consulter [`SPEC.md`](SPEC.md) avant toute implémentation.

---

## 1. Contexte Technique

- **Langage :** Java SE (JDK 17+ / 21), bibliothèque standard uniquement (**aucune** dépendance externe, pas de Maven/Gradle).
- **IDE cible :** Eclipse IDE (projet configuré avec `.project` et `.classpath`, sortie compilée dans `bin/`).
- **Architecture :** MVC strict (`modele`, `vue`, `controleur`, `app`) + 4 Patrons de Conception GoF (**Singleton**, **Stratégie**, **Composite**, **Observateur**).
- **Langue du code :** Identifiants métier, commentaires et Javadoc en **français** (sans accents dans les noms de classes/méthodes/variables, ex. `Seance`, `Siege`, `StrategieTarif`, `calculerPrix`).

---

## 2. Commandes de Compilation et d'Exécution

Toujours vérifier que le projet compile sans erreur ni avertissement avant tout commit :

```bash
# Compiler tout le projet (UTF-8)
mkdir -p bin
javac -encoding UTF-8 -d bin $(find src -name "*.java")

# Lancer l'application
java -cp bin app.Application
```

Sous Eclipse : `Project` → `Clean...` puis `Run As` → `Java Application` sur `app.Application`.

---

## 3. Règles d'Architecture Strictes (À NE JAMAIS VIOLER)

1. **Séparation MVC :**
   - `modele.*` ne doit **jamais** importer `vue.*`, `controleur.*` ou `app.*`.
   - `controleur.*` ne doit **jamais** contenir de `System.out.println` ni de `Scanner` ; il renvoie des données ou lève des exceptions métier.
   - `vue.*` ne doit **jamais** modifier directement l'état du modèle ; toute action passe par un contrôleur.
2. **Patron Stratégie (OCP & DIP) :**
   - **Interdit** d'écrire `if (type.equals("VIP"))` ou `switch (tarif)` pour calculer un prix dans `Reservation` ou `ControleurReservation`.
   - Utiliser exclusivement `StrategieTarif.calculerPrix(double prixBase)`.
3. **Patron Composite :**
   - `Siege` et `ZoneSalle` doivent tous deux implémenter `ElementSalle` et être manipulables de façon uniforme.
   - Ne pas casser la récursivité de `afficher`, `compterDisponibles`, `compterTotal` et `rechercherSiege`.
4. **Patron Observateur :**
   - `Seance` étend `Sujet` et ne connaît **jamais** les classes concrètes `VueSalle` ou `AfficheurNotification` (couplage uniquement à l'interface `Observateur`).
5. **Patron Singleton :**
   - Le constructeur de `GestionnaireCinema` doit rester `private`. Toujours passer par `GestionnaireCinema.getInstance()`.
6. **Contrats figés :**
   - Ne jamais renommer un package, une classe, une interface ou une signature publique définie dans `SPEC.md` sans validation collective des 5 membres.

---

## 4. Carte de Propriété des Fichiers (Équipe de 5)

**Règle d'or :** Un membre (ou son agent IA) ne modifie **que les fichiers de son périmètre**. Si une modification est nécessaire ailleurs, ouvrir une discussion ou une PR dédiée.

| Membre | Branche Git recommandée | Fichiers autorisés en écriture |
| :--- | :--- | :--- |
| **Membre 1 — Riadh** (#1) | `feat/m1-composite` | `src/modele/composite/*`, `src/modele/entites/Film.java`, section §3.1 de `docs/rapport/RAPPORT.md` |
| **Membre 2 — Moncef** (#2) | `feat/m2-strategie` | `src/modele/strategie/*`, `src/modele/entites/Client.java`, section §3.2 de `docs/rapport/RAPPORT.md` |
| **Membre 3 — Moh** (#3) | `feat/m3-observateur-reservation` | `src/modele/observateur/*`, `src/modele/entites/Seance.java`, `src/modele/entites/Reservation.java`, `src/modele/entites/Billet.java`, section §3.3 de `docs/rapport/RAPPORT.md` |
| **Membre 4 — Youcef** (#4) | `feat/m4-singleton-controleurs` | `src/modele/singleton/GestionnaireCinema.java`, `src/controleur/*`, diagramme de séquence dans `docs/uml/`, section §3.4 de `docs/rapport/RAPPORT.md` |
| **Membre 5 — Sifou** (#5) | `feat/m5-vues-integration` | `src/vue/*`, `src/app/Application.java`, diagramme global dans `docs/uml/`, assemblage final de `docs/rapport/RAPPORT.md` |

---

## 5. Conventions de Code Java

- **Nommage :**
  - Classes & Interfaces : `PascalCase` (ex. `Application`, `ZoneSalle`, `ControleurReservation`). Ne jamais créer de classe en minuscule.
  - Méthodes & Variables : `camelCase` (ex. `reserverSieges`, `prixBase`).
  - Constantes : `UPPER_SNAKE_CASE`.
- **Encapsulation :** Tous les attributs sont `private`. Exposer des listes en lecture seule (`Collections.unmodifiableList(...)`) quand nécessaire.
- **Validation & Exceptions :** Valider les paramètres dans les constructeurs et méthodes critiques (`IllegalArgumentException` pour une entrée invalide, `IllegalStateException` pour une règle métier violée comme un siège déjà réservé).
- **Documentation :** Ajouter une Javadoc concise (`/** ... */`) sur chaque classe et méthode publique (utile pour la section 4 du rapport).
- **Encodage :** UTF-8, fins de ligne LF, saut de ligne final sur chaque fichier.

---

## 6. Flux Git pour l'Équipe

1. **Ne jamais pousser directement des tests ou brouillons sur `main`** (garder `main` toujours compilable).
2. Créer sa branche depuis `main` à jour :
   ```bash
   git checkout main
   git pull origin main
   git checkout -b feat/m<N>-<sujet>
   ```
3. Messages de commit clairs (format Conventional Commits recommandé) :
   - `feat(composite): implementer Siege et ZoneSalle`
   - `feat(strategie): ajouter les 4 tarifs concrets`
   - `fix(seance): garantir atomicite de reserverSieges`
   - `docs(rapport): completer section 3.2 strategie`
4. Avant d'ouvrir une Pull Request vers `main` :
   - Rebaser ou fusionner `main` dans sa branche.
   - Vérifier que `javac -encoding UTF-8 -d bin $(find src -name "*.java")` passe avec **0 erreur**.
   - Vérifier `git status` : ne jamais commiter `bin/`, `*.class`, `.metadata/` ou des fichiers temporaires.
   - Faire relire par au moins 1 autre membre (en priorité celui dont le code dépend du vôtre).

---

## 7. Checklist Avant Validation d'une Tâche (Agent & Humain)

- [ ] Seuls les fichiers de mon périmètre ont été modifiés.
- [ ] Toutes les signatures publiques correspondent exactement à `SPEC.md`.
- [ ] Aucune violation MVC (pas de `System.out` dans `controleur` ni `modele`, sauf `ElementSalle.afficher`).
- [ ] Aucun `if/else` de tarification (Patron Stratégie respecté).
- [ ] Compilation propre en ligne de commande (`javac`) sans erreur.
- [ ] Cas limites testés (siège inexistant, siège déjà réservé, annulation double, prix négatif).
