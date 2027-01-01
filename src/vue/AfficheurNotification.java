package vue;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import modele.observateur.Observateur;
import modele.observateur.Sujet;

/** Observateur console affichant une notification horodatée à chaque événement de séance. */
public class AfficheurNotification implements Observateur {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    @Override
    public void mettreAJour(Sujet sujet, String message) {
        System.out.println();
        System.out.println("[NOTIFICATION] " + LocalDateTime.now().format(FORMAT) + " - " + message);
    }
}
