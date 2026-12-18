package modele.strategie;

/**
 * Stratégie concrète : Tarif Normal (100% du prix de base).
 * Responsable : Membre 2 (voir SPEC.md).
 */
public class TarifNormal implements StrategieTarif {

    private static final double COEFFICIENT = 1.00;
    private static final String NOM_TARIF = "Normal";

    @Override
    public double calculerPrix(double prixBase) {
        return StrategieTarif.appliquerCoefficient(prixBase, COEFFICIENT);
    }

    @Override
    public String getNomTarif() {
        return NOM_TARIF;
    }
}

