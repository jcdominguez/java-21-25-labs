package training.cours;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Gatherer;
import java.util.stream.Gatherers;

/// Les chiffres quotidiens d'une action : cours de clôture, volumes échangés,
/// variations d'un jour à l'autre.
final class Cours {

    static List<Double> moyennesGlissantes(List<Double> cours, int jours) {
        return cours.stream()
                .gather(Gatherers.windowSliding(jours))
                .map(fenetre -> fenetre.stream()
                        .mapToDouble(Double::doubleValue)
                        .average()
                        .orElseThrow())
                .toList();
    }

    static List<Integer> volumesCumules(List<Integer> volumes) {
        return volumes.stream()
                .gather(Gatherers.scan(() -> 0, Integer::sum))
                .toList();
    }

    static List<List<Double>> series(List<Double> variations) {
        return variations.stream()
                .gather(memeTendance())
                .toList();
    }

    /// État : la série en cours. L'integrator la ferme quand la tendance
    /// change ; le finisher émet la dernière, qu'aucun changement ne ferme.
    private static Gatherer<Double, ?, List<Double>> memeTendance() {
        return Gatherer.ofSequential(
                () -> new ArrayList<Double>(),
                (serie, variation, aval) -> {
                    if (!serie.isEmpty() && (serie.getLast() >= 0) != (variation >= 0)) {
                        aval.push(List.copyOf(serie));
                        serie.clear();
                    }
                    serie.add(variation);
                    return true;
                },
                (serie, aval) -> {
                    if (!serie.isEmpty()) {
                        aval.push(List.copyOf(serie));
                    }
                });
    }
}
