package modele.composite;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Composite représentant une salle, une zone ou une rangée (variante sécurité). */
public class ZoneSalle implements ElementSalle {
    private final String nom;
    private final List<ElementSalle> elements = new ArrayList<>();

    public ZoneSalle(String nom) {
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom de la zone ne peut pas etre vide.");
        }
        this.nom = nom.trim();
    }

    public void ajouter(ElementSalle element) {
        if (element == null) {
            throw new IllegalArgumentException("Impossible d'ajouter un élément null.");
        }
        elements.add(element);
    }

    public void retirer(ElementSalle element) {
        elements.remove(element);
    }

    /** Retourne une vue non modifiable pour protéger la structure interne. */
    public List<ElementSalle> getElements() {
        return Collections.unmodifiableList(elements);
    }

    @Override
    public String getNom() {
        return nom;
    }

    @Override
    public void afficher(String indentation) {
        System.out.println(indentation + "Zone: " + nom);
        for (ElementSalle e : elements) {
            e.afficher(indentation + "  ");
        }
    }

    @Override
    public int compterDisponibles() {
        int total = 0;
        for (ElementSalle e : elements) {
            total += e.compterDisponibles();
        }
        return total;
    }

    @Override
    public int compterTotal() {
        int total = 0;
        for (ElementSalle e : elements) {
            total += e.compterTotal();
        }
        return total;
    }

    @Override
    public Siege rechercherSiege(String code) {
        if (code == null || code.trim().isEmpty()) {
            return null;
        }
        for (ElementSalle e : elements) {
            Siege trouve = e.rechercherSiege(code);
            if (trouve != null) {
                return trouve;
            }
        }
        return null;
    }
}