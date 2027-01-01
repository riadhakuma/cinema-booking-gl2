package modele.strategie;

/** Tarif étudiant avec réduction de 25%. */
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
