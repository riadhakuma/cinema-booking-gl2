package modele.entites;

import modele.observateur.Sujet;

/**
 * Entité métier représentant une séance (projection d'un Film dans une ZoneSalle à un horaire donné).
 * Étend Sujet (Patron Observateur) pour notifier les vues à chaque réservation ou annulation.
 * Responsable : Membre 3 (voir SPEC.md).
 */
public class Seance extends Sujet {
    private String id;
    private Film film;
    private java.time.LocalDateTime horaire;
    private modele.composite.ZoneSalle salle;
    private double prixBase;

    public Seance(String id, Film film, java.time.LocalDateTime horaire, modele.composite.ZoneSalle salle, double prixBase) {
        this.id = id;
        this.film = film;
        this.horaire = horaire;
        this.salle = salle;
        this.prixBase = prixBase;
    }

    public String getId() {
        return id;
    }

    public Film getFilm() {
        return film;
    }

    public java.time.LocalDateTime getHoraire() {
        return horaire;
    }

    public modele.composite.ZoneSalle getSalle() {
        return salle;
    }

    public double getPrixBase() {
        return prixBase;
    }

    // --- PLACEHOLDERS POUR MEMBRE 3 ---
    public int getPlacesDisponibles() {
        return (salle != null) ? salle.compterDisponibles() : 0;
    }

    public int getCapaciteTotale() {
        return (salle != null) ? salle.compterTotal() : 0;
    }

    public java.util.List<modele.composite.Siege> reserverSieges(java.util.List<String> codesSieges) {
        // TODO (Membre 3): Implémenter la réservation atomique
        throw new UnsupportedOperationException("Non implémenté par Membre 3");
    }

    public void libererSieges(java.util.List<modele.composite.Siege> sieges) {
        // TODO (Membre 3): Implémenter la libération
        throw new UnsupportedOperationException("Non implémenté par Membre 3");
    }
}
