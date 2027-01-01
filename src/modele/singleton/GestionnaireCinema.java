package modele.singleton;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import modele.entites.Client;
import modele.entites.Film;
import modele.entites.Reservation;
import modele.entites.Seance;

/** Singleton centralisant le catalogue en mémoire (films, séances, clients, réservations). */
public class GestionnaireCinema {
    private static GestionnaireCinema instance;

    private final List<Film> films = new ArrayList<>();
    private final List<Seance> seances = new ArrayList<>();
    private final List<Client> clients = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();
    private int compteurReservation = 0;

    private GestionnaireCinema() {
    }

    /** Retourne l'unique instance du gestionnaire (création paresseuse thread-safe). */
    public static synchronized GestionnaireCinema getInstance() {
        if (instance == null) {
            instance = new GestionnaireCinema();
        }
        return instance;
    }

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
        if (id == null || id.trim().isEmpty()) {
            return null;
        }
        String cible = id.trim();
        for (Film f : films) {
            if (f.getId().equalsIgnoreCase(cible)) {
                return f;
            }
        }
        return null;
    }

    public void ajouterSeance(Seance seance) {
        if (seance == null) {
            throw new IllegalArgumentException("La séance ne peut pas être null.");
        }
        if (rechercherSeanceParId(seance.getId()) != null) {
            throw new IllegalStateException("Une séance avec cet ID existe déjà : " + seance.getId());
        }
        seances.add(seance);
    }

    public List<Seance> getSeances() {
        return Collections.unmodifiableList(seances);
    }

    public List<Seance> getSeancesParFilm(String filmId) {
        List<Seance> resultat = new ArrayList<>();
        if (filmId == null || filmId.trim().isEmpty()) {
            return Collections.unmodifiableList(resultat);
        }
        String cible = filmId.trim();
        for (Seance s : seances) {
            if (s.getFilm().getId().equalsIgnoreCase(cible)) {
                resultat.add(s);
            }
        }
        return Collections.unmodifiableList(resultat);
    }

    public Seance rechercherSeanceParId(String id) {
        if (id == null || id.trim().isEmpty()) {
            return null;
        }
        String cible = id.trim();
        for (Seance s : seances) {
            if (s.getId().equalsIgnoreCase(cible)) {
                return s;
            }
        }
        return null;
    }

    public void ajouterClient(Client client) {
        if (client == null) {
            throw new IllegalArgumentException("Le client ne peut pas être null.");
        }
        if (rechercherClientParId(client.getId()) != null) {
            throw new IllegalStateException("Un client avec cet ID existe déjà : " + client.getId());
        }
        clients.add(client);
    }

    public List<Client> getClients() {
        return Collections.unmodifiableList(clients);
    }

    public Client rechercherClientParId(String id) {
        if (id == null || id.trim().isEmpty()) {
            return null;
        }
        String cible = id.trim();
        for (Client c : clients) {
            if (c.getId().equalsIgnoreCase(cible)) {
                return c;
            }
        }
        return null;
    }

    public void enregistrerReservation(Reservation reservation) {
        if (reservation == null) {
            throw new IllegalArgumentException("La réservation ne peut pas être null.");
        }
        if (rechercherReservationParId(reservation.getId()) != null) {
            throw new IllegalStateException("Une réservation avec cet ID existe déjà : " + reservation.getId());
        }
        reservations.add(reservation);
    }

    public List<Reservation> getReservations() {
        return Collections.unmodifiableList(reservations);
    }

    public List<Reservation> getReservationsParClient(String clientId) {
        List<Reservation> resultat = new ArrayList<>();
        if (clientId == null || clientId.trim().isEmpty()) {
            return Collections.unmodifiableList(resultat);
        }
        String cible = clientId.trim();
        for (Reservation r : reservations) {
            if (r.getClient().getId().equalsIgnoreCase(cible)) {
                resultat.add(r);
            }
        }
        return Collections.unmodifiableList(resultat);
    }

    public Reservation rechercherReservationParId(String id) {
        if (id == null || id.trim().isEmpty()) {
            return null;
        }
        String cible = id.trim();
        for (Reservation r : reservations) {
            if (r.getId().equalsIgnoreCase(cible)) {
                return r;
            }
        }
        return null;
    }

    public synchronized String genererIdReservation() {
        compteurReservation++;
        return String.format("RES-%03d", compteurReservation);
    }

    /** Remet toutes les collections et le compteur à zéro (utile pour les tests). */
    public void reinitialiser() {
        films.clear();
        seances.clear();
        clients.clear();
        reservations.clear();
        compteurReservation = 0;
    }
}
