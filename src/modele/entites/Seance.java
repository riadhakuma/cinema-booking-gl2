package modele.entites;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import modele.composite.Siege;
import modele.composite.ZoneSalle;
import modele.observateur.Sujet;

/** Projection d'un film dans une salle dédiée ; notifie ses observateurs à chaque changement. */
public class Seance extends Sujet {
    private static final DateTimeFormatter FORMAT_HORAIRE = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final String id;
    private final Film film;
    private final LocalDateTime horaire;
    private final ZoneSalle salle;
    private final double prixBase;

    public Seance(String id, Film film, LocalDateTime horaire, ZoneSalle salle, double prixBase) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("L'identifiant de la séance ne peut pas être vide.");
        }
        if (film == null) {
            throw new IllegalArgumentException("Le film ne peut pas être null.");
        }
        if (horaire == null) {
            throw new IllegalArgumentException("L'horaire ne peut pas être null.");
        }
        if (salle == null) {
            throw new IllegalArgumentException("La salle ne peut pas être null.");
        }
        if (prixBase < 0) {
            throw new IllegalArgumentException("Le prix de base ne peut pas être négatif.");
        }
        this.id = id.trim();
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

    public int getPlacesDisponibles() {
        return salle.compterDisponibles();
    }

    public int getCapaciteTotale() {
        return salle.compterTotal();
    }

    public Siege trouverSiege(String code) {
        if (code == null || code.trim().isEmpty()) {
            return null;
        }
        return salle.rechercherSiege(code);
    }

    /** Réservation atomique : tous les sièges sont vérifiés avant d'en bloquer un seul. */
    public List<Siege> reserverSieges(List<String> codesSieges) {
        if (codesSieges == null || codesSieges.isEmpty()) {
            throw new IllegalArgumentException("La liste des codes de sièges ne peut pas être vide.");
        }

        List<Siege> siegesAReserver = new ArrayList<>();
        for (String code : codesSieges) {
            if (code == null || code.trim().isEmpty()) {
                throw new IllegalArgumentException("Un code de siège est vide.");
            }
            Siege siege = trouverSiege(code);
            if (siege == null) {
                throw new IllegalArgumentException("Siège introuvable : " + code);
            }
            if (siege.isReserve()) {
                throw new IllegalStateException("Le siège " + siege.getCode() + " est déjà réservé.");
            }
            if (siegesAReserver.contains(siege)) {
                throw new IllegalArgumentException("Le siège " + siege.getCode() + " est demandé plusieurs fois.");
            }
            siegesAReserver.add(siege);
        }

        for (Siege siege : siegesAReserver) {
            siege.reserver();
        }

        notifierObservateurs("Réservation confirmée pour le(s) siège(s) " + codesSieges + " — Séance " + id);
        return Collections.unmodifiableList(siegesAReserver);
    }

    /** Libère les sièges donnés puis notifie les vues abonnées. */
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
