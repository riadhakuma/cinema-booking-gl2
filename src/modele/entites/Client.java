package modele.entites;

/** Représente un client effectuant des réservations. */
public class Client {
    private final String id;
    private final String nom;
    private final String email;
    private final String telephone;

    public Client(String id, String nom, String email, String telephone) {
        this.id = exigerNonVide(id, "L'identifiant du client");
        this.nom = exigerNonVide(nom, "Le nom du client");
        this.email = exigerNonVide(email, "L'email du client");
        this.telephone = (telephone == null) ? "" : telephone.trim();
    }

    private static String exigerNonVide(String valeur, String champ) {
        if (valeur == null || valeur.trim().isEmpty()) {
            throw new IllegalArgumentException(champ + " ne peut pas être vide.");
        }
        return valeur.trim();
    }

    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }

    public String getTelephone() {
        return telephone;
    }

    @Override
    public String toString() {
        return nom + " (" + id + ") - " + email + (telephone.isEmpty() ? "" : " | " + telephone);
    }
}
