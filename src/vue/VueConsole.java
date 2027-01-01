package vue;

import controleur.ControleurCinema;
import controleur.ControleurReservation;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;
import modele.entites.Billet;
import modele.entites.Client;
import modele.entites.Film;
import modele.entites.Reservation;
import modele.entites.Seance;
import modele.strategie.StrategieTarif;
import modele.strategie.TarifEnfant;
import modele.strategie.TarifEtudiant;
import modele.strategie.TarifNormal;
import modele.strategie.TarifVIP;

/** Vue console principale : gère le menu interactif et délègue aux contrôleurs. */
public class VueConsole {
    private final ControleurCinema cinema;
    private final ControleurReservation reservations;
    private final VueSalle vueSalle;
    private final Scanner scanner = new Scanner(System.in);
    private Client clientActif;

    public VueConsole(ControleurCinema cinema, ControleurReservation reservations, VueSalle vueSalle) {
        this.cinema = cinema;
        this.reservations = reservations;
        this.vueSalle = vueSalle;
    }

    /** Boucle principale du menu ; intercepte les erreurs de saisie sans quitter. */
    public void demarrer() {
        if (!cinema.listerClients().isEmpty()) {
            clientActif = cinema.listerClients().get(0);
        }
        boolean continuer = true;
        while (continuer) {
            try {
                afficherMenu();
                continuer = traiter(lire("Choix : "));
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Erreur : " + e.getMessage());
            } catch (NoSuchElementException e) {
                continuer = false;
            }
        }
        System.out.println("Au revoir !");
    }

    private void afficherMenu() {
        System.out.println();
        System.out.println("=== CINEMA === Client actif : "
                + (clientActif == null ? "aucun" : clientActif.getNom()));
        System.out.println("1. Lister les films");
        System.out.println("2. Lister les séances");
        System.out.println("3. Afficher le plan d'une salle");
        System.out.println("4. Réserver des places");
        System.out.println("5. Annuler une réservation");
        System.out.println("6. Historique des réservations");
        System.out.println("7. Changer / créer un client");
        System.out.println("0. Quitter");
    }

    private boolean traiter(String choix) {
        switch (choix) {
            case "1":
                listerFilms();
                break;
            case "2":
                listerSeances();
                break;
            case "3":
                vueSalle.afficherPlan(choisirSeance());
                break;
            case "4":
                reserver();
                break;
            case "5":
                annuler();
                break;
            case "6":
                afficherHistorique();
                break;
            case "7":
                changerClient();
                break;
            case "0":
                return false;
            default:
                System.out.println("Choix invalide.");
        }
        return true;
    }

    private String lire(String invite) {
        System.out.print(invite);
        return scanner.nextLine().trim();
    }

    private void listerFilms() {
        for (Film f : cinema.listerFilms()) {
            System.out.println(f);
            System.out.println("    " + f.getSynopsis());
        }
    }

    private void listerSeances() {
        String filmId = lire("Id du film (Entrée = toutes) : ");
        List<Seance> liste = filmId.isEmpty()
                ? cinema.listerSeances()
                : cinema.listerSeancesParFilm(filmId);
        if (liste.isEmpty()) {
            System.out.println("Aucune séance.");
        }
        liste.forEach(System.out::println);
    }

    private Seance choisirSeance() {
        cinema.listerSeances().forEach(System.out::println);
        Seance seance = cinema.obtenirSeance(lire("Id de la séance : "));
        if (seance == null) {
            throw new IllegalArgumentException("Séance introuvable.");
        }
        return seance;
    }

    private void reserver() {
        if (clientActif == null) {
            throw new IllegalStateException("Choisissez d'abord un client (option 7).");
        }
        Seance seance = choisirSeance();
        vueSalle.afficherPlan(seance);
        List<String> codes = new ArrayList<>();
        for (String code : lire("Sièges (ex. A1,A2) : ").split("[,\\s]+")) {
            if (!code.isEmpty()) {
                codes.add(code.toUpperCase());
            }
        }
        if (codes.isEmpty()) {
            throw new IllegalArgumentException("Veuillez saisir au moins un code de siège.");
        }
        Reservation r = reservations.creerReservation(
                clientActif.getId(), seance.getId(), codes, choisirTarif());
        System.out.printf("Réservation %s créée. Total : %.2f DA%n", r.getId(), r.calculerMontant());
        for (Billet billet : reservations.genererBillets(r)) {
            System.out.println(billet.formaterBillet());
        }
    }

    private StrategieTarif choisirTarif() {
        List<StrategieTarif> tarifs = List.of(
                new TarifNormal(), new TarifEtudiant(), new TarifVIP(), new TarifEnfant());
        for (int i = 0; i < tarifs.size(); i++) {
            System.out.println((i + 1) + ". " + tarifs.get(i).getNomTarif());
        }
        String saisie = lire("Tarif : ");
        if (!saisie.matches("[1-4]")) {
            throw new IllegalArgumentException("Tarif invalide.");
        }
        return tarifs.get(Integer.parseInt(saisie) - 1);
    }

    private void annuler() {
        String id = lire("Id de la réservation (ex. RES-001) : ");
        reservations.annulerReservation(id);
        System.out.println("Réservation annulée.");
    }

    private void afficherHistorique() {
        boolean toutes = lire("Toutes les réservations ? (o/n) : ").equalsIgnoreCase("o");
        if (!toutes && clientActif == null) {
            throw new IllegalStateException("Aucun client actif.");
        }
        List<Reservation> liste = toutes
                ? reservations.listerReservations()
                : reservations.listerReservationsClient(clientActif.getId());
        if (liste.isEmpty()) {
            System.out.println("Aucune réservation.");
        }
        liste.forEach(System.out::println);
    }

    private void changerClient() {
        cinema.listerClients().forEach(System.out::println);
        String id = lire("Id du client (Entrée = nouveau) : ");
        if (id.isEmpty()) {
            Client nouveau = new Client("C" + (cinema.listerClients().size() + 1),
                    lire("Nom : "), lire("Email : "), lire("Téléphone : "));
            cinema.ajouterClient(nouveau);
            clientActif = nouveau;
        } else {
            Client client = cinema.obtenirClient(id);
            if (client == null) {
                throw new IllegalArgumentException("Client introuvable : " + id);
            }
            clientActif = client;
        }
    }
}
