package modele.composite;

/** Composant commun du patron Composite (siège isolé ou zone hiérarchique). */
public interface ElementSalle {
    String getNom();

    void afficher(String indentation);

    int compterDisponibles();

    int compterTotal();

    Siege rechercherSiege(String code);
}
