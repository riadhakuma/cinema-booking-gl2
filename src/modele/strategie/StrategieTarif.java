package modele.strategie;

/**
 * Interface du patron Stratégie pour le calcul du tarif d'un billet.
 * Responsable : Membre 2 (voir SPEC.md).
 */
public interface StrategieTarif {
    double calculerPrix(double prixBase);
    String getNomTarif();
}
