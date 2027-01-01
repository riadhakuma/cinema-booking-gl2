package modele.composite;

/** Feuille du patron Composite : un siège individuel avec son état libre/réservé. */
public class Siege implements ElementSalle {
    private final String code;
    private boolean reserve;

    public Siege(String code) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Le code du siège ne peut pas être null ou vide.");
        }
        this.code = code.trim();
        this.reserve = false;
    }

    public String getCode() {
        return code;
    }

    public boolean isReserve() {
        return reserve;
    }

    public void reserver() {
        if (this.reserve) {
            throw new IllegalStateException("Le siège " + code + " est déjà réservé.");
        }
        this.reserve = true;
    }

    public void liberer() {
        this.reserve = false;
    }

    @Override
    public String getNom() {
        return code;
    }

    @Override
    public void afficher(String indentation) {
        System.out.println(indentation + "[" + code + (reserve ? ":X" : ":L") + "]");
    }

    @Override
    public int compterDisponibles() {
        return reserve ? 0 : 1;
    }

    @Override
    public int compterTotal() {
        return 1;
    }

    @Override
    public Siege rechercherSiege(String code) {
        if (code != null && this.code.equalsIgnoreCase(code.trim())) {
            return this;
        }
        return null;
    }
}
