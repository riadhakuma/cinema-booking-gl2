package modele.singleton;

/**
 * Patron Singleton : instance unique gérant les films, salles, séances, clients et réservations.
 * Responsable : Membre 4 (voir SPEC.md).
 */
public class GestionnaireCinema {
    private static GestionnaireCinema instance;

    private GestionnaireCinema() {
        // TODO (Membre 4): Initialiser les collections internes (films, salles, seances, clients, reservations).
    }

    public static synchronized GestionnaireCinema getInstance() {
        if (instance == null) {
            instance = new GestionnaireCinema();
        }
        return instance;
    }

    // TODO (Membre 4): Méthodes CRUD & recherche pour films, salles, séances, clients et réservations.
}
