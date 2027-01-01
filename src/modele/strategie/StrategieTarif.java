package modele.strategie;

/** Stratégie de calcul de prix pour un billet (patron Stratégie). */
public interface StrategieTarif {
    double calculerPrix(double prixBase);

    String getNomTarif();

    /** Validation commune pour éviter de dupliquer le test prixBase < 0. */
    static double appliquerCoefficient(double prixBase, double coefficient) {
        if (prixBase < 0) {
            throw new IllegalArgumentException("Le prix de base ne peut pas être négatif : " + prixBase);
        }
        return prixBase * coefficient;
    }
}
