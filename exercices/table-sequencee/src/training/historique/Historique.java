package training.historique;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/// L'historique des pages consultées : chaque page n'y figure qu'une fois,
/// avec son nombre de visites, la plus récemment visitée en dernier.
final class Historique {
    private final Map<String, Integer> visites = new LinkedHashMap<>();

    /// Écrit avant Java 21 : pour placer la page à la fin, il faut la retirer
    /// puis la remettre.
    void visiter(String page) {
        Integer nombre = visites.remove(page);
        visites.put(page, nombre == null ? 1 : nombre + 1);
    }

    int nombreDeVisites(String page) {
        return visites.getOrDefault(page, 0);
    }

    /// Écrit avant Java 21 : il faut parcourir toutes les pages pour atteindre
    /// la dernière.
    String derniere() {
        String trouvee = null;
        for (String page : visites.keySet()) {
            trouvee = page;
        }
        return trouvee;
    }

    /// À écrire : la page visitée il y a le plus longtemps.
    String plusAncienne() {
        return null; // à écrire
    }

    /// À écrire : retirer de l'historique la page la plus ancienne et la renvoyer.
    String oublierPlusAncienne() {
        return null; // à écrire
    }

    /// À écrire : les pages, de la plus récente à la plus ancienne.
    List<String> plusRecentesDAbord() {
        return List.of(); // à écrire
    }
}
