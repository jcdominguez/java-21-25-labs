package training.config;

import java.util.List;
import java.util.Map;

public final class ConfigurationTest {
    private static int echecs = 0;

    public static void main(String[] args) {
        verifier("Lire un port numérique",
                Configuration.port("9090") == 9090);
        verifier("Revenir à 8080 sur un port non numérique",
                Configuration.port("abc") == 8080);
        verifier("Garder la première valeur d'une clé en double",
                Map.of("port", "9090", "hote", "localhost").equals(Configuration.enTable(List.of(
                        new Parametre("port", "9090"),
                        new Parametre("hote", "localhost"),
                        new Parametre("port", "7070")))));
        verifier("Donner la clé d'un paramètre",
                "port".equals(Configuration.cleDe(new Parametre("port", "9090"))));
        verifier("Répondre « (aucune) » pour un commentaire",
                "(aucune)".equals(Configuration.cleDe(new Commentaire("# serveur"))));
        verifier("Répondre « (aucune) » pour une ligne vide",
                "(aucune)".equals(Configuration.cleDe(new LigneVide())));
        conclure("Variables et patterns anonymes");
    }

    private static void verifier(String intitule, boolean reussi) {
        System.out.println((reussi ? "OK    " : "ÉCHEC ") + intitule);
        if (!reussi) {
            echecs++;
        }
    }

    private static void conclure(String sujet) {
        if (echecs == 0) {
            System.out.println(sujet + " : exercice validé");
        } else {
            System.out.println(echecs + " vérification(s) en échec");
            System.exit(1);
        }
    }
}
