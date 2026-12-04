package training.mediatheque;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/// Une médiathèque recommande des livres à ses lecteurs.
final class Mediatheque {

    /// Étape 1, à écrire : évaluer un livre selon une stratégie.
    static Recommandation evaluer(Livre livre, Strategie strategie) {
        return null; // à écrire
    }

    /// Étape 2, à écrire : les livres que le lecteur n'a pas lus, de score
    /// positif, du meilleur score au moins bon.
    static List<Recommandation> recommander(Lecteur lecteur, List<Livre> catalogue, Strategie strategie) {
        return List.of(); // à écrire
    }

    /// Étape 3, à réécrire selon la variante choisie : les deux catalogues
    /// sont chargés en parallèle, puis fusionnés.
    static List<Livre> chargerCatalogue() {
        CompletableFuture<List<Livre>> local = CompletableFuture.supplyAsync(Sources::catalogueLocal);
        CompletableFuture<List<Livre>> partenaire = CompletableFuture.supplyAsync(Sources::cataloguePartenaire);
        return local.thenCombine(partenaire, Mediatheque::fusionner).join();
    }

    /// Un livre présent dans les deux catalogues n'apparaît qu'une fois.
    static List<Livre> fusionner(List<Livre> premier, List<Livre> second) {
        Map<String, Livre> parIdentifiant = new LinkedHashMap<>();
        for (Livre livre : premier) {
            parIdentifiant.putIfAbsent(livre.id(), livre);
        }
        for (Livre livre : second) {
            parIdentifiant.putIfAbsent(livre.id(), livre);
        }
        return List.copyOf(parIdentifiant.values());
    }

    /// Étape 4, à écrire : pour chaque nom, charger la fiche du lecteur puis
    /// lui recommander des livres de ses genres préférés. Le résultat garde
    /// l'ordre des noms.
    static Map<String, List<Recommandation>> recommanderATous(List<String> noms, List<Livre> catalogue) {
        return Map.of(); // à écrire
    }

    /// Étape 5, à écrire : découper les recommandations en pages.
    static List<List<Recommandation>> pages(List<Recommandation> recommandations, int taille) {
        return List.of(); // à écrire
    }
}
