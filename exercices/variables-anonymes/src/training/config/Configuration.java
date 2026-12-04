package training.config;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/// Lecture d'un fichier de configuration déjà découpé en lignes.
final class Configuration {

    /// Le port lu dans le texte, ou 8080 si le texte n'est pas un nombre.
    static int port(String texte) {
        try {
            return Integer.parseInt(texte);
        } catch (NumberFormatException erreur) {
            return 8080;
        }
    }

    /// Les paramètres sous forme de table. Si une clé apparaît deux fois,
    /// la première valeur l'emporte.
    static Map<String, String> enTable(List<Parametre> parametres) {
        return parametres.stream()
                .collect(Collectors.toMap(Parametre::cle, Parametre::valeur,
                        (premiere, seconde) -> premiere));
    }

    /// À écrire : la clé d'une ligne, ou « (aucune) » si la ligne n'en porte pas.
    static String cleDe(Ligne ligne) {
        return ""; // à écrire
    }
}
