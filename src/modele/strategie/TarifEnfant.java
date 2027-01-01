package modele.strategie;

/** Tarif enfant avec réduction de 40%. */
public class TarifEnfant implements StrategieTarif {
    private static final double COEFFICIENT = 0.60;
    private static final String NOM_TARIF = "Enfant (-40%)";

    @Override
    public double calculerPrix(double prixBase) {
        return StrategieTarif.appliquerCoefficient(prixBase, COEFFICIENT);
    }

    @Override
    public String getNomTarif() {
        return NOM_TARIF;
    }
}
