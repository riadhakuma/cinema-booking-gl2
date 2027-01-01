package modele.strategie;

/** Tarif VIP avec supplément de 40%. */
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
