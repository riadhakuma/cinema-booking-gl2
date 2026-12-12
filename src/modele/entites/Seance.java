package modele.entites;

import modele.observateur.Sujet;

/**
 * Entité métier représentant une séance (projection d'un Film dans une ZoneSalle à un horaire donné).
 * Étend Sujet (Patron Observateur) pour notifier les vues à chaque réservation ou annulation.
 * Responsable : Membre 3 (voir SPEC.md).
 */
public class Seance extends Sujet {
    // TODO (Membre 3): Attributs (id, film, horaire, salle: ZoneSalle, prixBase),
    // méthodes reserverSiege(String code), libererSiege(String code), getPlacesDisponibles(), etc.
}
