package modele.strategie;

/**
 * Interface du patron Stratégie pour le calcul du tarif d'un billet.
 * Responsable : Membre 2 (voir SPEC.md).
 */
public interface StrategieTarif {

    /**
     * Calcule le prix final à partir du prix de base de la séance.
     *
     * @param prixBase prix de base en DA (>= 0)
     * @return prix calculé selon la stratégie tarifaire
     * @throws IllegalArgumentException si prixBase est négatif ou invalide
     */
    double calculerPrix(double prixBase);

    /**
     * Retourne le libellé lisible de la stratégie tarifaire.
     *
     * @return nom du tarif
     */
    String getNomTarif();
}

