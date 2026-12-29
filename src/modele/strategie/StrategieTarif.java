package modele.strategie;

public interface StrategieTarif {
    double calculerPrix(double prixBase);

    String getNomTarif();

    static double appliquerCoefficient(double prixBase, double coefficient) {
        if (prixBase < 0) {
            throw new IllegalArgumentException("Le prix de base ne peut pas être négatif : " + prixBase);
        }
        return prixBase * coefficient;
    }
}
