package controleur;

import java.util.List;
import modele.composite.Siege;
import modele.entites.Billet;
import modele.entites.Client;
import modele.entites.Reservation;
import modele.entites.Seance;
import modele.singleton.GestionnaireCinema;
import modele.strategie.StrategieTarif;

/** Contrôleur MVC orchestrant la création, l'annulation et l'historique des réservations. */
public class ControleurReservation {
    private final GestionnaireCinema gestionnaire = GestionnaireCinema.getInstance();

    /** Valide les entrées, réserve les sièges atomiquement et enregistre la réservation. */
    public Reservation creerReservation(String clientId, String seanceId, List<String> codesSieges, StrategieTarif strategie) {
        Client client = gestionnaire.rechercherClientParId(clientId);
        if (client == null) {
            throw new IllegalArgumentException("Client introuvable : " + clientId);
        }
        Seance seance = gestionnaire.rechercherSeanceParId(seanceId);
        if (seance == null) {
            throw new IllegalArgumentException("Séance introuvable : " + seanceId);
        }
        if (codesSieges == null || codesSieges.isEmpty()) {
            throw new IllegalArgumentException("La liste des codes de sièges ne peut pas être vide.");
        }
        if (strategie == null) {
            throw new IllegalArgumentException("La stratégie tarifaire ne peut pas être null.");
        }

        List<Siege> siegesReserves = seance.reserverSieges(codesSieges);
        String idReservation = gestionnaire.genererIdReservation();
        Reservation reservation = new Reservation(idReservation, client, seance, siegesReserves, strategie);
        gestionnaire.enregistrerReservation(reservation);
        return reservation;
    }

    public List<Billet> genererBillets(Reservation reservation) {
        if (reservation == null) {
            throw new IllegalArgumentException("La réservation ne peut pas être null.");
        }
        return reservation.genererBillets();
    }

    public void annulerReservation(String reservationId) {
        if (reservationId == null || reservationId.trim().isEmpty()) {
            throw new IllegalArgumentException("L'identifiant de la réservation ne peut pas être vide.");
        }
        Reservation reservation = gestionnaire.rechercherReservationParId(reservationId);
        if (reservation == null) {
            throw new IllegalArgumentException("Réservation introuvable : " + reservationId);
        }
        reservation.annuler();
    }

    public List<Reservation> listerReservations() {
        return gestionnaire.getReservations();
    }

    public List<Reservation> listerReservationsClient(String clientId) {
        return gestionnaire.getReservationsParClient(clientId);
    }
}
