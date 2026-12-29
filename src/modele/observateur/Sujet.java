package modele.observateur;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Classe abstraite Sujet du patron Observateur.
 */
public abstract class Sujet {
    private final List<Observateur> observateurs = new ArrayList<>();

    /**
     * Ajoute un observateur s'il n'est pas null et pas deja inscrit.
     */
    public void ajouterObservateur(Observateur observateur) {
        if (observateur != null && !observateurs.contains(observateur)) {
            observateurs.add(observateur);
        }
    }

    /**
     * Retire un observateur de la liste des abonnes.
     */
    public void retirerObservateur(Observateur observateur) {
        if (observateur != null) {
            observateurs.remove(observateur);
        }
    }

    /**
     * Notifie tous les observateurs inscrits avec un message.
     */
    protected void notifierObservateurs(String message) {
        for (Observateur observateur : new ArrayList<>(observateurs)) {
            observateur.mettreAJour(this, message);
        }
    }

    /**
     * Retourne une vue non modifiable des observateurs inscrits.
     */
    protected List<Observateur> getObservateurs() {
        return Collections.unmodifiableList(observateurs);
    }
}
