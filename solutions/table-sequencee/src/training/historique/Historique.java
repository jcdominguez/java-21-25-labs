package training.historique;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.SequencedMap;

/// L'historique des pages consultées : chaque page n'y figure qu'une fois,
/// avec son nombre de visites, la plus récemment visitée en dernier.
final class Historique {
    /// Déclaré `SequencedMap` : c'est ce type qui donne accès aux deux extrémités.
    private final SequencedMap<String, Integer> visites = new LinkedHashMap<>();

    /// `putLast` place la page à la fin, qu'elle soit nouvelle ou déjà présente.
    void visiter(String page) {
        visites.putLast(page, nombreDeVisites(page) + 1);
    }

    int nombreDeVisites(String page) {
        return visites.getOrDefault(page, 0);
    }

    String derniere() {
        return visites.lastEntry().getKey();
    }

    String plusAncienne() {
        return visites.firstEntry().getKey();
    }

    String oublierPlusAncienne() {
        return visites.pollFirstEntry().getKey();
    }

    List<String> plusRecentesDAbord() {
        return List.copyOf(visites.sequencedKeySet().reversed());
    }
}
