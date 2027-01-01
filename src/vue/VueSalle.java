package vue;

import modele.entites.Seance;
import modele.observateur.Observateur;
import modele.observateur.Sujet;

/** Observateur affichant le plan de salle actualisé lors d'une réservation ou annulation. */
public class VueSalle implements Observateur {
    @Override
    public void mettreAJour(Sujet sujet, String message) {
        if (sujet instanceof Seance) {
            System.out.println("--- Mise à jour du plan de salle ---");
            afficherPlan((Seance) sujet);
        }
    }

    /** Affiche l'arborescence de la salle et le nombre de places restantes. */
    public void afficherPlan(Seance seance) {
        System.out.println(seance.getFilm().getTitre() + " - séance " + seance.getId());
        seance.getSalle().afficher("  ");
        System.out.println("Places disponibles : " + seance.getPlacesDisponibles()
                + " / " + seance.getCapaciteTotale());
    }
}