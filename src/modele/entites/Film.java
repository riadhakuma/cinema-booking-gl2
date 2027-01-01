package modele.entites;

/** Représente un film programmé au cinéma. */
public class Film {
    private final String id;
    private final String titre;
    private final String genre;
    private final int dureeMinutes;
    private final String synopsis;

    public Film(String id, String titre, String genre, int dureeMinutes, String synopsis) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("L'identifiant du film ne peut pas être vide.");
        }
        if (titre == null || titre.trim().isEmpty()) {
            throw new IllegalArgumentException("Le titre du film ne peut pas être vide.");
        }
        if (dureeMinutes <= 0) {
            throw new IllegalArgumentException("La durée doit être strictement positive.");
        }
        this.id = id.trim();
        this.titre = titre.trim();
        this.genre = (genre == null) ? "" : genre.trim();
        this.dureeMinutes = dureeMinutes;
        this.synopsis = (synopsis == null) ? "" : synopsis.trim();
    }

    public String getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public String getGenre() {
        return genre;
    }

    public int getDureeMinutes() {
        return dureeMinutes;
    }

    public String getSynopsis() {
        return synopsis;
    }

    @Override
    public String toString() {
        return titre + "[" + genre + "," + dureeMinutes + "min] (" + id + ")";
    }

}
