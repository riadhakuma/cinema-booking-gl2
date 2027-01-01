package controleur;

import java.util.List;
import modele.entites.Client;
import modele.entites.Film;
import modele.entites.Seance;
import modele.singleton.GestionnaireCinema;

/** Contrôleur MVC dédié à la gestion et la consultation du catalogue. */
public class ControleurCinema {
    private final GestionnaireCinema gestionnaire = GestionnaireCinema.getInstance();

    public void ajouterFilm(Film film) {
        gestionnaire.ajouterFilm(film);
    }

    public List<Film> listerFilms() {
        return gestionnaire.getFilms();
    }

    public Film obtenirFilm(String id) {
        return gestionnaire.rechercherFilmParId(id);
    }

    public void ajouterSeance(Seance seance) {
        gestionnaire.ajouterSeance(seance);
    }

    public List<Seance> listerSeances() {
        return gestionnaire.getSeances();
    }

    public List<Seance> listerSeancesParFilm(String filmId) {
        return gestionnaire.getSeancesParFilm(filmId);
    }

    public Seance obtenirSeance(String id) {
        return gestionnaire.rechercherSeanceParId(id);
    }

    public void ajouterClient(Client client) {
        gestionnaire.ajouterClient(client);
    }

    public List<Client> listerClients() {
        return gestionnaire.getClients();
    }

    public Client obtenirClient(String id) {
        return gestionnaire.rechercherClientParId(id);
    }
}
