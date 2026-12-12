package modele.composite;

/**
 * Composant abstrait du patron Composite représentant un élément d'une salle
 * (un siège individuel ou une zone/rangée/salle entière).
 * Responsable : Membre 1 (voir SPEC.md).
 */
public interface ElementSalle {
    String getNom();
    void afficher(String indentation);
    int compterDisponibles();
    int compterTotal();
    Siege rechercherSiege(String code);
}
