package training.cours;

import java.util.List;

public final class CoursTest {
    private static int echecs = 0;

    public static void main(String[] args) {
        verifier("Calculer les moyennes glissantes sur deux jours",
                List.of(11.0, 13.0, 15.0).equals(Cours.moyennesGlissantes(List.of(10.0, 12.0, 14.0, 16.0), 2)));
        verifier("Cumuler les volumes jour après jour",
                List.of(100, 150, 175).equals(Cours.volumesCumules(List.of(100, 50, 25))));
        verifier("Regrouper les jours consécutifs de même tendance",
                List.of(List.of(1.5, 0.5), List.of(-0.25, -1.0), List.of(2.0))
                        .equals(Cours.series(List.of(1.5, 0.5, -0.25, -1.0, 2.0))));
        verifier("Ne rien produire pour une période vide",
                Cours.series(List.of()).isEmpty());
        conclure("Gatherers du JDK et finisher");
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
