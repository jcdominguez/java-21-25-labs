package training.journal;

import java.util.List;

/// Lecture du journal des événements d'un compte.
final class Journal {

    /// Pas de `default` : si un quatrième événement apparaît, ce `switch`
    /// ne compile plus.
    static String decrire(Evenement evenement) {
        return switch (evenement) {
            case Connexion(String utilisateur) -> "connexion : " + utilisateur;
            case Deconnexion(String utilisateur, int minutes) ->
                    "déconnexion : " + utilisateur + " après " + minutes + " min";
            case EchecConnexion(String utilisateur, int tentative) when tentative >= 3 ->
                    "alerte : " + utilisateur + ", " + tentative + " échecs";
            case EchecConnexion(String utilisateur, _) -> "échec : " + utilisateur;
        };
    }

    static int minutesDeSession(List<Evenement> journal, String utilisateur) {
        int total = 0;
        for (Evenement evenement : journal) {
            if (evenement instanceof Deconnexion(String qui, int minutes) && qui.equals(utilisateur)) {
                total += minutes;
            }
        }
        return total;
    }
}
