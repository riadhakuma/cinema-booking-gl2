package vue;

import modele.observateur.Observateur;
import modele.observateur.Sujet;

/**
 * Observateur de notifications (implémente Observateur).
 * Affiche un message de confirmation lors d'une réservation ou d'une annulation.
 * Responsable : Membre 5 (voir SPEC.md).
 */
public class AfficheurNotification implements Observateur {
    @Override
    public void mettreAJour(Sujet sujet, String message) {
        // TODO (Membre 5): Formater et afficher la notification reçue de la séance.
        throw new UnsupportedOperationException("TODO (Membre 5)");
    }
}
