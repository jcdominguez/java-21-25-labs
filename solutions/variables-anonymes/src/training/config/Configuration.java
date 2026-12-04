package training.config;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/// Lecture d'un fichier de configuration déjà découpé en lignes.
final class Configuration {

    static int port(String texte) {
        try {
            return Integer.parseInt(texte);
        } catch (NumberFormatException _) {
            return 8080;
        }
    }

    static Map<String, String> enTable(List<Parametre> parametres) {
        return parametres.stream()
                .collect(Collectors.toMap(Parametre::cle, Parametre::valeur,
                        (premiere, _) -> premiere));
    }

    static String cleDe(Ligne ligne) {
        return switch (ligne) {
            case Parametre(String cle, _) -> cle;
            case Commentaire _, LigneVide _ -> "(aucune)";
        };
    }
}
