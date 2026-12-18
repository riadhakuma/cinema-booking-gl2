package modele.strategie;

/**
 * Stratégie concrète : Tarif VIP (+40% sur le prix de base).
 * Responsable : Membre 2 (voir SPEC.md).
 */
public class TarifVIP implements StrategieTarif {

    private static final double COEFFICIENT = 1.40;
    private static final String NOM_TARIF = "VIP (+40%)";

    @Override
    public double calculerPrix(double prixBase) {
        return StrategieTarif.appliquerCoefficient(prixBase, COEFFICIENT);
    }

    @Override
    public String getNomTarif() {
        return NOM_TARIF;
    }
}

