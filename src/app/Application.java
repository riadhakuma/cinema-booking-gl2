package app;

import controleur.ControleurCinema;
import controleur.ControleurReservation;
import java.time.LocalDate;
import java.time.LocalDateTime;
import modele.composite.Siege;
import modele.composite.ZoneSalle;
import modele.entites.Client;
import modele.entites.Film;
import modele.entites.Seance;
import vue.AfficheurNotification;
import vue.VueConsole;
import vue.VueSalle;

/** Point d'entrée : initialise les données de démo, câble le MVC et lance la console. */
public class Application {
    public static void main(String[] args) {
        ControleurCinema cinema = new ControleurCinema();
        VueSalle vueSalle = new VueSalle();
        AfficheurNotification afficheur = new AfficheurNotification();

        Film f1 = new Film("F1", "Inception", "Science-fiction", 148, "Un voleur s'infiltre dans les rêves.");
        Film f2 = new Film("F2", "Le Roi Lion", "Animation", 88, "Un lionceau reprend sa place de roi.");
        Film f3 = new Film("F3", "Interstellar", "Science-fiction", 169, "Un voyage à travers un trou de ver.");
        cinema.ajouterFilm(f1);
        cinema.ajouterFilm(f2);
        cinema.ajouterFilm(f3);

        LocalDateTime demain = LocalDate.now().plusDays(1).atTime(14, 0);
        Seance[] seances = {
            new Seance("S1", f1, demain, creerSalle("Salle 1"), 600),
            new Seance("S2", f2, demain.plusHours(3), creerSalle("Salle 1"), 500),
            new Seance("S3", f3, demain.plusHours(6), creerSalle("Salle 2"), 700)
        };
        for (Seance seance : seances) {
            seance.ajouterObservateur(afficheur);
            seance.ajouterObservateur(vueSalle);
            cinema.ajouterSeance(seance);
        }

        cinema.ajouterClient(new Client("C1", "Amine", "amine@example.com", "0550000001"));
        cinema.ajouterClient(new Client("C2", "Sara", "sara@example.com", "0550000002"));

        new VueConsole(cinema, new ControleurReservation(), vueSalle).demarrer();
    }

    // Chaque séance reçoit sa propre instance d'arbre ZoneSalle pour isoler les réservations (RG3).
    private static ZoneSalle creerSalle(String nom) {
        ZoneSalle salle = new ZoneSalle(nom);
        ZoneSalle standard = new ZoneSalle("Zone Standard");
        standard.ajouter(creerRangee("A", 4));
        standard.ajouter(creerRangee("B", 4));
        ZoneSalle vip = new ZoneSalle("Zone VIP");
        vip.ajouter(creerRangee("V", 3));
        salle.ajouter(standard);
        salle.ajouter(vip);
        return salle;
    }

    private static ZoneSalle creerRangee(String lettre, int nombre) {
        ZoneSalle rangee = new ZoneSalle("Rangée " + lettre);
        for (int i = 1; i <= nombre; i++) {
            rangee.ajouter(new Siege(lettre + i));
        }
        return rangee;
    }
}
