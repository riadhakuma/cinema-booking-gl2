package modele.entites;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import modele.composite.Siege;
import modele.strategie.StrategieTarif;

/**
 * Entite metier representant une reservation effectuee par un Client pour une Seance.
 */
public class Reservation {
    public enum Statut {
        CONFIRMEE,
        ANNULEE
    }

    private final String id;
    private final Client client;
    private final Seance seance;
    private final List<Siege> sieges;
    private StrategieTarif strategieTarif;
    private final LocalDateTime dateReservation;
    private Statut statut;

    /**
     * Construit une reservation confirmee.
     */
    public Reservation(String id, Client client, Seance seance, List<Siege> sieges, StrategieTarif strategieTarif) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("L'identifiant de la reservation ne peut pas etre vide.");
        }
        if (client == null) {
            throw new IllegalArgumentException("Le client ne peut pas etre null.");
        }
        if (seance == null) {
            throw new IllegalArgumentException("La seance ne peut pas etre null.");
        }
        if (sieges == null || sieges.isEmpty()) {
            throw new IllegalArgumentException("La reservation doit contenir au moins un siege.");
        }
        if (strategieTarif == null) {
            throw new IllegalArgumentException("La strategie tarifaire ne peut pas etre null.");
        }
        this.id = id;
        this.client = client;
        this.seance = seance;
        this.sieges = new ArrayList<>(sieges);
        this.strategieTarif = strategieTarif;
        this.dateReservation = LocalDateTime.now();
        this.statut = Statut.CONFIRMEE;
    }

    public String getId() {
        return id;
    }

    public Client getClient() {
        return client;
    }

    public Seance getSeance() {
        return seance;
    }

    public List<Siege> getSieges() {
        return Collections.unmodifiableList(sieges);
    }

    public StrategieTarif getStrategieTarif() {
        return strategieTarif;
    }

    public LocalDateTime getDateReservation() {
        return dateReservation;
    }

    public Statut getStatut() {
        return statut;
    }

    /**
     * Modifie dynamiquement la strategie tarifaire de la reservation.
     */
    public void setStrategieTarif(StrategieTarif strategie) {
        if (strategie == null) {
            throw new IllegalArgumentException("La strategie tarifaire ne peut pas etre null.");
        }
        this.strategieTarif = strategie;
    }

    /**
     * Calcule le montant total via StrategieTarif.
     */
    public double calculerMontant() {
        return sieges.size() * strategieTarif.calculerPrix(seance.getPrixBase());
    }

    /**
     * Genere un billet par siege reserve.
     */
    public List<Billet> genererBillets() {
        double prixUnitaire = strategieTarif.calculerPrix(seance.getPrixBase());
        List<Billet> billets = new ArrayList<>();
        for (Siege siege : sieges) {
            String codeBillet = id + "-" + siege.getCode();
            billets.add(new Billet(codeBillet, this, siege, prixUnitaire));
        }
        return billets;
    }

    /**
     * Annule la reservation et libere ses sieges.
     */
    public void annuler() {
        if (statut == Statut.ANNULEE) {
            throw new IllegalStateException("La reservation " + id + " est deja annulee.");
        }
        this.statut = Statut.ANNULEE;
        seance.libererSieges(sieges);
    }

    @Override
    public String toString() {
        List<String> codes = new ArrayList<>();
        for (Siege s : sieges) {
            codes.add(s.getCode());
        }
        return String.format("[%s] Client: %s | Seance: %s (%s) | Sieges: %s | Tarif: %s | Total: %.2f DA | Statut: %s",
                id,
                client.getNom(),
                seance.getId(),
                seance.getFilm().getTitre(),
                codes,
                strategieTarif.getNomTarif(),
                calculerMontant(),
                statut);
    }
}
