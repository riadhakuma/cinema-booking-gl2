package modele.composite;

/**
 * Feuille du patron Composite représentant un siège individuel dans une salle.
 * Responsable : Membre 1 (voir SPEC.md).
 */
public class Siege implements ElementSalle {
    // TODO (Membre 1): Attributs (code, estReserve, categorie/supplement éventuel) et constructeur.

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
