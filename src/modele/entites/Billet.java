package modele.entites;

import java.time.format.DateTimeFormatter;

import modele.composite.Siege;

/**
 * Entite metier representant un billet genere pour un siege reserve.
 */
public class Billet {
    private static final DateTimeFormatter FORMAT_HORAIRE = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final String codeBillet;
    private final Reservation reservation;
    private final Siege siege;
    private final double prixFinal;

    /**
     * Construit un billet pour un siege donne d'une reservation.
     */
    public Billet(String codeBillet, Reservation reservation, Siege siege, double prixFinal) {
        if (codeBillet == null || codeBillet.isBlank()) {
            throw new IllegalArgumentException("Le code billet ne peut pas etre vide.");
        }
        if (reservation == null) {
            throw new IllegalArgumentException("La reservation ne peut pas etre null.");
        }
        if (siege == null) {
            throw new IllegalArgumentException("Le siege ne peut pas etre null.");
        }
        if (prixFinal < 0) {
            throw new IllegalArgumentException("Le prix final ne peut pas etre negatif.");
        }
        this.codeBillet = codeBillet;
        this.reservation = reservation;
        this.siege = siege;
        this.prixFinal = prixFinal;
    }

    public String getCodeBillet() {
        return codeBillet;
    }

    public Reservation getReservation() {
        return reservation;
    }

    public Siege getSiege() {
        return siege;
    }

    public double getPrixFinal() {
        return prixFinal;
    }

    /**
     * Retourne une representation formatee du billet.
     */
    public String formaterBillet() {
        Seance seance = reservation.getSeance();
        return String.format(
                "+----------------------------------------+%n"
                + "| BILLET : %-29s |%n"
                + "| Film   : %-29s |%n"
                + "| Horaire: %-29s |%n"
                + "| Salle  : %-29s |%n"
                + "| Siege  : %-29s |%n"
                + "| Client : %-29s |%n"
                + "| Tarif  : %-29s |%n"
                + "| Prix   : %-26.2f DA |%n"
                + "+----------------------------------------+",
                codeBillet,
                seance.getFilm().getTitre(),
                seance.getHoraire().format(FORMAT_HORAIRE),
                seance.getSalle().getNom(),
                siege.getCode(),
                reservation.getClient().getNom(),
                reservation.getStrategieTarif().getNomTarif(),
                prixFinal
        );
    }

    @Override
    public String toString() {
        return formaterBillet();
    }
}
