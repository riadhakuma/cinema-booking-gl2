package vue;

import modele.entites.Seance;
import modele.observateur.Observateur;
import modele.observateur.Sujet;

/** Vue du plan de salle, rafraichie a chaque notification d'une seance. */
public class VueSalle implements Observateur {
    @Override
    public void mettreAJour(Sujet sujet, String message) {
        if (sujet instanceof Seance) {
            System.out.println("--- Mise à jour du plan de salle ---");
            afficherPlan((Seance) sujet);
        }
    }

    /** Affiche le plan de la salle et les places restantes. */
    public void afficherPlan(Seance seance) {
        System.out.println(seance.getFilm().getTitre() + " - séance " + seance.getId());
        seance.getSalle().afficher("  ");
        System.out.println("Places disponibles : " + seance.getPlacesDisponibles()
                + " / " + seance.getCapaciteTotale());
    }
}

