package modele.entites;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import modele.composite.Siege;
import modele.composite.ZoneSalle;
import modele.observateur.Sujet;

/**
 * Entite metier representant une seance (projection d'un Film dans une ZoneSalle a un horaire donne).
 */
public class Seance extends Sujet {
    private static final DateTimeFormatter FORMAT_HORAIRE = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final String id;
    private final Film film;
    private final LocalDateTime horaire;
    private final ZoneSalle salle;
    private final double prixBase;

    /**
     * Construit une nouvelle seance avec son propre arbre de salle.
     */
    public Seance(String id, Film film, LocalDateTime horaire, ZoneSalle salle, double prixBase) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("L'identifiant de la seance ne peut pas etre vide.");
        }
        if (film == null) {
            throw new IllegalArgumentException("Le film ne peut pas etre null.");
        }
        if (horaire == null) {
            throw new IllegalArgumentException("L'horaire ne peut pas etre null.");
        }
        if (salle == null) {
            throw new IllegalArgumentException("La salle ne peut pas etre null.");
        }
        if (prixBase < 0) {
            throw new IllegalArgumentException("Le prix de base ne peut pas etre negatif.");
        }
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

    public LocalDateTime getHoraire() {
        return horaire;
    }

    public ZoneSalle getSalle() {
        return salle;
    }

    public double getPrixBase() {
        return prixBase;
    }

    /**
     * Retourne le nombre de places disponibles pour cette seance.
     */
    public int getPlacesDisponibles() {
        return salle.compterDisponibles();
    }

    /**
     * Retourne la capacite totale de la salle pour cette seance.
     */
    public int getCapaciteTotale() {
        return salle.compterTotal();
    }

    /**
     * Recherche un siege par son code dans la salle de cette seance.
     */
    public Siege trouverSiege(String code) {
        if (code == null || code.isBlank()) {
            return null;
        }
        return salle.rechercherSiege(code);
    }

    /**
     * Reserve une liste de sieges de maniere atomique et notifie les observateurs.
     */
    public List<Siege> reserverSieges(List<String> codesSieges) {
        if (codesSieges == null || codesSieges.isEmpty()) {
            throw new IllegalArgumentException("La liste des codes de sieges ne peut pas etre vide.");
        }

        List<Siege> siegesAReserver = new ArrayList<>();
        for (String code : codesSieges) {
            if (code == null || code.isBlank()) {
                throw new IllegalArgumentException("Un code de siege est vide.");
            }
            Siege siege = trouverSiege(code);
            if (siege == null) {
                throw new IllegalArgumentException("Siege introuvable : " + code);
            }
            if (siege.isReserve()) {
                throw new IllegalStateException("Le siege " + siege.getCode() + " est deja reserve.");
            }
            if (siegesAReserver.contains(siege)) {
                throw new IllegalArgumentException("Le siege " + siege.getCode() + " est demande plusieurs fois.");
            }
            siegesAReserver.add(siege);
        }

        for (Siege siege : siegesAReserver) {
            siege.reserver();
        }

        notifierObservateurs("Réservation confirmée pour le(s) siège(s) " + codesSieges + " — Séance " + id);
        return Collections.unmodifiableList(siegesAReserver);
    }

    /**
     * Libere une liste de sieges et notifie les observateurs.
     */
    public void libererSieges(List<Siege> sieges) {
        if (sieges == null || sieges.isEmpty()) {
            return;
        }
        for (Siege siege : sieges) {
            if (siege != null) {
                siege.liberer();
            }
        }
        notifierObservateurs("Annulation : siège(s) libéré(s) — Séance " + id);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | %s | %s | %.2f DA | %d/%d libres",
                id,
                film.getTitre(),
                horaire.format(FORMAT_HORAIRE),
                salle.getNom(),
                prixBase,
                getPlacesDisponibles(),
                getCapaciteTotale());
    }
}
