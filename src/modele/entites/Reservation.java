package modele.entites;

/**
 * Entité métier représentant une réservation effectuée par un Client pour une Seance.
 * Utilise StrategieTarif (Patron Stratégie) pour calculer le montant total sans if/else.
 * Responsable : Membre 3 (voir SPEC.md).
 */
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDateTime;
import modele.strategie.StrategieTarif;
import modele.composite.Siege;

public class Reservation {
    public enum Statut { CONFIRMEE, ANNULEE }

    private String id;
    private Client client;
    private Seance seance;
    private List<Siege> sieges;
    private StrategieTarif strategieTarif;
    private LocalDateTime dateReservation;
    private Statut statut;

    public Reservation(String id, Client client, Seance seance, List<Siege> sieges, StrategieTarif strategieTarif) {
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
        return sieges;
    }

    public StrategieTarif getStrategieTarif() {
        return strategieTarif;
    }

    public Statut getStatut() {
        return statut;
    }

    // --- PLACEHOLDERS POUR MEMBRE 3 ---
    public double calculerMontant() {
        // TODO (Membre 3): Implémenter selon RG5
        return 0;
    }

    public void annuler() {
        // TODO (Membre 3): Implémenter RG6
        throw new UnsupportedOperationException("Non implémenté par Membre 3");
    }

    public List<Billet> genererBillets() {
        // TODO (Membre 3): Implémenter UC5
        return new ArrayList<>();
    }
}
