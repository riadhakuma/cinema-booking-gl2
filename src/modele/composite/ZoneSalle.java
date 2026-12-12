package modele.composite;

/**
 * Composite du patron Composite représentant une zone, une rangée ou une salle complète.
 * Responsable : Membre 1 (voir SPEC.md).
 */
public class ZoneSalle implements ElementSalle {
    // TODO (Membre 1): Attributs (nom, List<ElementSalle> elements), constructeur, ajouter(), retirer().

    @Override
    public String getNom() {
        throw new UnsupportedOperationException("TODO (Membre 1)");
    }

    @Override
    public void afficher(String indentation) {
        throw new UnsupportedOperationException("TODO (Membre 1)");
    }

    @Override
    public int compterDisponibles() {
        throw new UnsupportedOperationException("TODO (Membre 1)");
    }

    @Override
    public int compterTotal() {
        throw new UnsupportedOperationException("TODO (Membre 1)");
    }

    @Override
    public Siege rechercherSiege(String code) {
        throw new UnsupportedOperationException("TODO (Membre 1)");
    }
}
