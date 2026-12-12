package modele.observateur;

/**
 * Interface Observateur du patron Observateur.
 * Les vues (VueSalle, AfficheurNotification) l'implémentent pour réagir aux changements d'une séance.
 * Responsable : Membre 3 (voir SPEC.md).
 */
public interface Observateur {
    void mettreAJour(Sujet sujet, String message);
}
