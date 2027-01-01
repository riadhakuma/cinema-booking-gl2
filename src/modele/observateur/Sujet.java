package modele.observateur;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Classe de base du patron Observateur gérant la liste des abonnés. */
public abstract class Sujet {
    private final List<Observateur> observateurs = new ArrayList<>();

    public void ajouterObservateur(Observateur observateur) {
        if (observateur != null && !observateurs.contains(observateur)) {
            observateurs.add(observateur);
        }
    }

    public void retirerObservateur(Observateur observateur) {
        if (observateur != null) {
            observateurs.remove(observateur);
        }
    }

    protected void notifierObservateurs(String message) {
        // Copie défensive pour éviter une ConcurrentModificationException si un observateur se désabonne.
        for (Observateur observateur : new ArrayList<>(observateurs)) {
            observateur.mettreAJour(this, message);
        }
    }

    protected List<Observateur> getObservateurs() {
        return Collections.unmodifiableList(observateurs);
    }
}
