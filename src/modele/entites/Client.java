package modele.entites;

/**
 * Entité métier représentant un client effectuant des réservations.
 * Responsable : Membre 2 (voir SPEC.md).
 */
public class Client {

    private final String id;
    private final String nom;
    private final String email;
    private final String telephone;

    /**
     * Crée un client avec validation des champs obligatoires.
     *
     * @param id        identifiant unique du client
     * @param nom       nom complet du client (non vide)
     * @param email     adresse email du client (non vide)
     * @param telephone numéro de téléphone (optionnel)
     * @throws IllegalArgumentException si id, nom ou email est vide ou null
     */
    public Client(String id, String nom, String email, String telephone) {
        this.id = exigerNonVide(id, "L'identifiant du client");
        this.nom = exigerNonVide(nom, "Le nom du client");
        this.email = exigerNonVide(email, "L'email du client");
        this.telephone = (telephone == null) ? "" : telephone.trim();
    }

    private static String exigerNonVide(String valeur, String champ) {
        if (valeur == null || valeur.isBlank()) {
            throw new IllegalArgumentException(champ + " ne peut pas être vide.");
        }
        return valeur.trim();
    }

    /** @return identifiant du client */
    public String getId() {
        return id;
    }

    /** @return nom du client */
    public String getNom() {
        return nom;
    }

    /** @return adresse email du client */
    public String getEmail() {
        return email;
    }

    /** @return numéro de téléphone du client */
    public String getTelephone() {
        return telephone;
    }

    /**
     * Retourne une représentation textuelle lisible du client.
     *
     * @return description formatée du client
     */
    @Override
    public String toString() {
        return nom + " (" + id + ") - " + email + (telephone.isEmpty() ? "" : " | " + telephone);
    }
}

