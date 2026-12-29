package modele.singleton;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import modele.entites.Film;
import modele.entites.Seance;
import modele.entites.Client;
import modele.entites.Reservation;

/**
 * Patron Singleton : instance unique gérant les films, salles, séances, clients et réservations.
 * Responsable : Membre 4 (voir SPEC.md).
 */
public class GestionnaireCinema {
    private static GestionnaireCinema instance;

    // Collections internes
    private final List<Film> films;
    private final List<Seance> seances;
    private final List<Client> clients;
    private final List<Reservation> reservations;
    private int compteurReservation = 0;

    private GestionnaireCinema() {
        this.films = new ArrayList<>();
        this.seances = new ArrayList<>();
        this.clients = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

    public static synchronized GestionnaireCinema getInstance() {
        if (instance == null) {
            instance = new GestionnaireCinema();
        }
        return instance;
    }

    // --- GESTION FILMS ---
    public void ajouterFilm(Film film) {
        if (film == null) {
            throw new IllegalArgumentException("Le film ne peut pas être null.");
        }
        if (rechercherFilmParId(film.getId()) != null) {
            throw new IllegalStateException("Un film avec cet ID existe déjà : " + film.getId());
        }
        films.add(film);
    }

    public List<Film> getFilms() {
        return Collections.unmodifiableList(films);
    }

    public Film rechercherFilmParId(String id) {
        return films.stream()
                .filter(f -> f.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }

    // --- GESTION SEANCES ---
    public void ajouterSeance(Seance seance) {
        if (seance != null) seances.add(seance);
    }

    public List<Seance> getSeances() {
        return Collections.unmodifiableList(seances);
    }

    public Seance rechercherSeanceParId(String id) {
        return seances.stream()
                .filter(s -> s.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }

    // --- GESTION CLIENTS ---
    public void ajouterClient(Client client) {
        if (client != null) clients.add(client);
    }

    public List<Client> getClients() {
        return Collections.unmodifiableList(clients);
    }

    public Client rechercherClientParId(String id) {
        return clients.stream()
                .filter(c -> c.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }

    // --- GESTION RESERVATIONS ---
    public void enregistrerReservation(Reservation reservation) {
        if (reservation != null) reservations.add(reservation);
    }

    public List<Reservation> getReservations() {
        return Collections.unmodifiableList(reservations);
    }

    public Reservation rechercherReservationParId(String id) {
        return reservations.stream()
                .filter(r -> r.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }

    public synchronized String genererIdReservation() {
        compteurReservation++;
        return String.format("RES-%03d", compteurReservation);
    }

    public void reinitialiser() {
        films.clear();
        seances.clear();
        clients.clear();
        reservations.clear();
        compteurReservation = 0;
    }
}
