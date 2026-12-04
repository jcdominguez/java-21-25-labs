package training.mediatheque;

import java.util.List;
import java.util.Set;

/// Les services consultés par la médiathèque. Chaque appel attend une
/// réponse : 100 ms pour un catalogue, 50 ms pour la fiche d'un lecteur.
final class Sources {
    static final Livre DUNE = new Livre("1", "Dune", "Herbert", "sf", 4.6);
    static final Livre FONDATION = new Livre("2", "Fondation", "Asimov", "sf", 4.4);
    static final Livre ROSE = new Livre("3", "Le Nom de la rose", "Eco", "policier", 4.5);
    static final Livre ROBOTS = new Livre("4", "Les Robots", "Asimov", "sf", 4.1);
    static final Livre BASKERVILLE = new Livre("5", "Le Chien des Baskerville", "Doyle", "policier", 3.9);
    static final Livre DALLOWAY = new Livre("6", "Mrs Dalloway", "Woolf", "roman", 4.0);

    static List<Livre> catalogueLocal() {
        attendre(100);
        return List.of(DUNE, FONDATION, ROSE);
    }

    /// Le partenaire possède aussi « Le Nom de la rose ».
    static List<Livre> cataloguePartenaire() {
        attendre(100);
        return List.of(ROSE, ROBOTS, BASKERVILLE, DALLOWAY);
    }

    /// Tous les lecteurs aiment la science-fiction et ont déjà lu « Dune ».
    static Lecteur fiche(String nom) {
        attendre(50);
        return new Lecteur(nom, Set.of("sf"), Set.of("1"));
    }

    private static void attendre(long millisecondes) {
        try {
            Thread.sleep(millisecondes);
        } catch (InterruptedException interruption) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Appel interrompu", interruption);
        }
    }
}
