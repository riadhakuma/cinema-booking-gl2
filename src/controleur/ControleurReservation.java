package controleur;

/**
 * Contrôleur dédié au cycle de vie des réservations (SRP) :
 * sélection de sièges, application de StrategieTarif, génération des billets et annulation.
 * Responsable : Membre 4 (voir SPEC.md).
 */
import java.util.List;
import java.util.ArrayList;
import modele.singleton.GestionnaireCinema;
import modele.entites.Reservation;
import modele.entites.Seance;
import modele.entites.Client;
import modele.entites.Billet;
import modele.composite.Siege;
import modele.strategie.StrategieTarif;

public class ControleurReservation {
    private final GestionnaireCinema gestionnaire = GestionnaireCinema.getInstance();

    /**
     * Crée une réservation après validation et blocage des sièges.
     */
    public Reservation creerReservation(String clientId, String seanceId, List<String> codesSieges, StrategieTarif strategie) {
        Client client = gestionnaire.rechercherClientParId(clientId);
        Seance seance = gestionnaire.rechercherSeanceParId(seanceId);

        if (client == null || seance == null || codesSieges == null || codesSieges.isEmpty() || strategie == null) {
            throw new IllegalArgumentException("Paramètres de réservation invalides.");
        }

        // TODO (Membre 4): Lorsque Membre 3 aura fini d'implémenter Seance.reserverSieges(codesSieges),
        // décommenter la ligne suivante pour bloquer les sièges.
        // List<Siege> siegesReserves = seance.reserverSieges(codesSieges);
        
        // Simulation pour l'instant (à supprimer une fois Seance.reserverSieges implémenté)
        List<Siege> siegesReserves = new ArrayList<>(); 

        String idReservation = gestionnaire.genererIdReservation();
        Reservation reservation = new Reservation(idReservation, client, seance, siegesReserves, strategie);
        
        gestionnaire.enregistrerReservation(reservation);
        return reservation;
    }

    public List<Billet> genererBillets(Reservation reservation) {
        if (reservation == null) return new ArrayList<>();
        return reservation.genererBillets();
    }

    public void annulerReservation(String reservationId) {
        Reservation reservation = gestionnaire.rechercherReservationParId(reservationId);
        if (reservation != null) {
            reservation.annuler();
        }
    }

    public List<Reservation> listerReservations() {
        return gestionnaire.getReservations();
    }

    public List<Reservation> listerReservationsClient(String clientId) {
        List<Reservation> result = new ArrayList<>();
        for (Reservation r : gestionnaire.getReservations()) {
            if (r.getClient().getId().equalsIgnoreCase(clientId)) {
                result.add(r);
            }
        }
        return result;
    }
}
