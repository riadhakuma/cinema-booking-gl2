package modele.entites;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import modele.composite.Siege;

/** Billet nominatif généré pour un siège d'une réservation. */
public class Billet {
    private static final DateTimeFormatter FORMAT_HORAIRE = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final String codeBillet;
    private final Reservation reservation;
    private final Siege siege;
    private final double prixFinal;

    public Billet(String codeBillet, Reservation reservation, Siege siege, double prixFinal) {
        if (codeBillet == null || codeBillet.trim().isEmpty()) {
            throw new IllegalArgumentException("Le code billet ne peut pas être vide.");
        }
        if (reservation == null) {
            throw new IllegalArgumentException("La réservation ne peut pas être null.");
        }
        if (siege == null) {
            throw new IllegalArgumentException("Le siège ne peut pas être null.");
        }
        if (prixFinal < 0) {
            throw new IllegalArgumentException("Le prix final ne peut pas être négatif.");
        }
        this.codeBillet = codeBillet.trim();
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

    /** Construit un encadré texte lisible pour l'affichage console. */
    public String formaterBillet() {
        Seance seance = reservation.getSeance();
        List<String> lignes = new ArrayList<>();
        lignes.add("BILLET : " + codeBillet);
        lignes.add("Film   : " + seance.getFilm().getTitre());
        lignes.add("Horaire: " + seance.getHoraire().format(FORMAT_HORAIRE));
        lignes.add("Salle  : " + seance.getSalle().getNom());
        lignes.add("Siège  : " + siege.getCode());
        lignes.add("Client : " + reservation.getClient().getNom());
        lignes.add("Tarif  : " + reservation.getStrategieTarif().getNomTarif());
        lignes.add(String.format("Prix   : %.2f DA", prixFinal));

        int largeur = 38;
        for (String ligne : lignes) {
            if (ligne.length() > largeur) {
                largeur = ligne.length();
            }
        }

        String bordure = "+" + "-".repeat(largeur + 2) + "+";
        StringBuilder sb = new StringBuilder();
        sb.append(bordure).append(System.lineSeparator());
        for (String ligne : lignes) {
            sb.append("| ").append(String.format("%-" + largeur + "s", ligne)).append(" |").append(System.lineSeparator());
        }
        sb.append(bordure);
        return sb.toString();
    }

    @Override
    public String toString() {
        return formaterBillet();
    }
}
