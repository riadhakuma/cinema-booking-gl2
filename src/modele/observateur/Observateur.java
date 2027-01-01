package modele.observateur;

/** Interface des observateurs abonnés aux changements d'état d'un sujet. */
public interface Observateur {
    void mettreAJour(Sujet sujet, String message);
}
