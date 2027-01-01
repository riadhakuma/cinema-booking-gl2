package modele.entites;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import modele.composite.Siege;
import modele.strategie.StrategieTarif;

/** Associe un client, une séance, des sièges et une stratégie tarifaire. */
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

    public Reservation(String id, Client client, Seance seance, List<Siege> sieges, StrategieTarif strategieTarif) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("L'identifiant de la réservation ne peut pas être vide.");
        }
        if (client == null) {
            throw new IllegalArgumentException("Le client ne peut pas être null.");
        }
        if (seance == null) {
            throw new IllegalArgumentException("La séance ne peut pas être null.");
        }
        if (sieges == null || sieges.isEmpty()) {
            throw new IllegalArgumentException("La réservation doit contenir au moins un siège.");
        }
        for (Siege siege : sieges) {
            if (siege == null) {
                throw new IllegalArgumentException("Un siège de la réservation ne peut pas être null.");
            }
        }
        if (strategieTarif == null) {
            throw new IllegalArgumentException("La stratégie tarifaire ne peut pas être null.");
        }
        this.id = id.trim();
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

    public void setStrategieTarif(StrategieTarif strategie) {
        if (strategie == null) {
            throw new IllegalArgumentException("La stratégie tarifaire ne peut pas être null.");
        }
        this.strategieTarif = strategie;
    }

    /** Calcule le montant total via la stratégie active (aucun if/else sur le tarif). */
    public double calculerMontant() {
        return sieges.size() * strategieTarif.calculerPrix(seance.getPrixBase());
    }

    public List<Billet> genererBillets() {
        double prixUnitaire = strategieTarif.calculerPrix(seance.getPrixBase());
        List<Billet> billets = new ArrayList<>();
        for (Siege siege : sieges) {
            billets.add(new Billet(id + "-" + siege.getCode(), this, siege, prixUnitaire));
        }
        return billets;
    }

    /** Passe la réservation à ANNULEE et libère ses sièges (interdit si déjà annulée). */
    public void annuler() {
        if (statut == Statut.ANNULEE) {
            throw new IllegalStateException("La réservation " + id + " est déjà annulée.");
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
        return String.format("[%s] Client: %s | Séance: %s (%s) | Sièges: %s | Tarif: %s | Total: %.2f DA | Statut: %s",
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
