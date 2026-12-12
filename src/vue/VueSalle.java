package vue;

import modele.observateur.Observateur;
import modele.observateur.Sujet;

/**
 * Vue de la salle et des disponibilités (implémente Observateur).
 * Se rafraîchit automatiquement dès qu'une séance notifie un changement.
 * Responsable : Membre 5 (voir SPEC.md).
 */
public class VueSalle implements Observateur {
    @Override
    public void mettreAJour(Sujet sujet, String message) {
        // TODO (Membre 5): Afficher le plan actualisé de la salle et le nombre de places restantes.
        throw new UnsupportedOperationException("TODO (Membre 5)");
    }
}
