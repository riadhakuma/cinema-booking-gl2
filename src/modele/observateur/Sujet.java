package modele.observateur;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe abstraite Sujet du patron Observateur.
 * Gère l'abonnement et la notification des observateurs.
 * Responsable : Membre 3 (voir SPEC.md).
 */
public abstract class Sujet {
    private final List<Observateur> observateurs = new ArrayList<>();

    public void ajouterObservateur(Observateur observateur) {
        // TODO (Membre 3): Ajouter l'observateur s'il n'est pas null ni déjà présent.
        throw new UnsupportedOperationException("TODO (Membre 3)");
    }

    public void retirerObservateur(Observateur observateur) {
        // TODO (Membre 3): Retirer l'observateur de la liste.
        throw new UnsupportedOperationException("TODO (Membre 3)");
    }

    protected void notifierObservateurs(String message) {
        // TODO (Membre 3): Parcourir la liste et appeler observateur.mettreAJour(this, message).
        throw new UnsupportedOperationException("TODO (Membre 3)");
    }

    protected List<Observateur> getObservateurs() {
        return observateurs;
    }
}
