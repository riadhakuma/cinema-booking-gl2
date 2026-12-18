package modele.strategie;

/**
 * Interface du patron Stratégie pour le calcul du tarif d'un billet.
 * Responsable : Membre 2 (voir SPEC.md).
 */
public interface StrategieTarif {

    /** Calcule le tarif final à partir d'un prix de base (>= 0). */
    double calculerPrix(double prixBase);

    /** Retourne le nom du tarif. */
    String getNomTarif();

    /** Valide que le prix de base est positif ou nul puis applique le coefficient. */
    static double appliquerCoefficient(double prixBase, double coefficient) {
        if (prixBase < 0) {
            throw new IllegalArgumentException("Le prix de base ne peut pas être négatif : " + prixBase);
        }
        return prixBase * coefficient;
    }
}


