package training.cours;

import java.util.ArrayList;
import java.util.List;

/// Les chiffres quotidiens d'une action : cours de clôture, volumes échangés,
/// variations d'un jour à l'autre.
final class Cours {

    /// Écrit avant Java 24 : deux boucles imbriquées sur des indices.
    static List<Double> moyennesGlissantes(List<Double> cours, int jours) {
        List<Double> moyennes = new ArrayList<>();
        for (int debut = 0; debut + jours <= cours.size(); debut++) {
            double somme = 0;
            for (int i = debut; i < debut + jours; i++) {
                somme += cours.get(i);
            }
            moyennes.add(somme / jours);
        }
        return moyennes;
    }

    /// À écrire : le volume cumulé à la fin de chaque jour.
    static List<Integer> volumesCumules(List<Integer> volumes) {
        return List.of(); // à écrire
    }

    /// À écrire (étape avancée) : les séries de jours consécutifs de même
    /// tendance. Une variation positive ou nulle est une hausse.
    static List<List<Double>> series(List<Double> variations) {
        return List.of(); // à écrire
    }
}
