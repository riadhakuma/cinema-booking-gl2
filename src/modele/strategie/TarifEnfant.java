package modele.strategie;

/**
 * Stratégie concrète : Tarif Enfant (-40% sur le prix de base).
 * Responsable : Membre 2 (voir SPEC.md).
 */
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

