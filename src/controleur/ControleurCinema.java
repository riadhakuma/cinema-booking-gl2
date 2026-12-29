package controleur;

import java.util.List;
import java.util.stream.Collectors;
import modele.singleton.GestionnaireCinema;
import modele.entites.Film;
import modele.entites.Seance;
import modele.entites.Client;

/**
 * Contrôleur principal (MVC & GRASP Contrôleur) gérant la consultation du catalogue
 * (films, séances, salles, clients).
 * Responsable : Membre 4 (voir SPEC.md).
 */
public class ControleurCinema {
    
    private final GestionnaireCinema gestionnaire = GestionnaireCinema.getInstance();

    // --- Gestion des Films ---
    public void ajouterFilm(Film film) {
        gestionnaire.ajouterFilm(film);
    }

    public List<Film> listerFilms() {
        return gestionnaire.getFilms();
    }

    public Film obtenirFilm(String id) {
        return gestionnaire.rechercherFilmParId(id);
    }

    // --- Gestion des Séances ---
    public void ajouterSeance(Seance seance) {
        gestionnaire.ajouterSeance(seance);
    }

    public List<Seance> listerSeances() {
        return gestionnaire.getSeances();
    }

    public List<Seance> listerSeancesParFilm(String filmId) {
        return gestionnaire.getSeances().stream()
                .filter(s -> s.getFilm().getId().equalsIgnoreCase(filmId))
                .collect(Collectors.toList());
    }

    public Seance obtenirSeance(String id) {
        return gestionnaire.rechercherSeanceParId(id);
    }

    // --- Gestion des Clients ---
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
