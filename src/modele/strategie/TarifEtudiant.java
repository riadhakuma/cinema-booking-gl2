package modele.strategie;

/**
 * Stratégie concrète : Tarif Étudiant (-25% sur le prix de base).
 * Responsable : Membre 2 (voir SPEC.md).
 */
public class TarifEtudiant implements StrategieTarif {

    private static final double COEFFICIENT = 0.75;
    private static final String NOM_TARIF = "Étudiant (-25%)";

    @Override
    public double calculerPrix(double prixBase) {
        return StrategieTarif.appliquerCoefficient(prixBase, COEFFICIENT);
    }

    @Override
    public String getNomTarif() {
        return NOM_TARIF;
    }
}

