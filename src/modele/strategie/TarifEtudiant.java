package modele.strategie;

/**
 * Stratégie concrète : Tarif Étudiant (ex: -25% sur le prix de base).
 * Responsable : Membre 2 (voir SPEC.md).
 */
public class TarifEtudiant implements StrategieTarif {
    @Override
    public double calculerPrix(double prixBase) {
        throw new UnsupportedOperationException("TODO (Membre 2)");
    }

    @Override
    public String getNomTarif() {
        throw new UnsupportedOperationException("TODO (Membre 2)");
    }
}
