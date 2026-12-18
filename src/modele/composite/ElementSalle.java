package modele.composite;

public interface ElementSalle {
    String getNom();

    void afficher(String indentation);

    int compterDisponibles();

    int compterTotal();

    Siege rechercherSiege(String code);
}
