package training.mediatheque;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.IntStream;

public final class MediathequeTest {
    private static int echecs = 0;

    public static void main(String[] args) {
        // Étape 1
        Recommandation parGenre = Mediatheque.evaluer(Sources.DUNE, new ParGenre(Set.of("sf")));
        verifier("Étape 1 : retenir un livre d'un genre suivi, avec sa note pour score",
                parGenre != null && parGenre.score() == 4.6 && "genre sf".equals(parGenre.raison()));
        Recommandation parNote = Mediatheque.evaluer(Sources.BASKERVILLE, new ParNote(4.0));
        verifier("Étape 1 : écarter un livre sous la note minimale, avec un score nul",
                parNote != null && parNote.score() == 0);
        Recommandation parAuteur = Mediatheque.evaluer(Sources.ROBOTS, new ParAuteur("Asimov"));
        verifier("Étape 1 : retenir un livre de l'auteur demandé",
                parAuteur != null && "auteur Asimov".equals(parAuteur.raison()));

        // Étape 2
        Lecteur alice = new Lecteur("alice", Set.of("sf"), Set.of("1"));
        List<Livre> tous = List.of(Sources.DUNE, Sources.FONDATION, Sources.ROSE,
                Sources.ROBOTS, Sources.BASKERVILLE, Sources.DALLOWAY);
        verifier("Étape 2 : recommander les livres non lus du genre, du meilleur au moins bon",
                List.of("2", "4").equals(Mediatheque.recommander(alice, tous, new ParGenre(alice.genresPreferes()))
                        .stream().map(recommandation -> recommandation.livre().id()).toList()));

        // Étape 3
        long debut = System.nanoTime();
        List<Livre> catalogue = Mediatheque.chargerCatalogue();
        long dureeMs = (System.nanoTime() - debut) / 1_000_000;
        System.out.println("Durée mesurée : " + dureeMs + " ms pour deux catalogues de 100 ms.");
        verifier("Étape 3 : fusionner les deux catalogues sans doublon",
                List.of("1", "2", "3", "4", "5", "6").equals(catalogue.stream().map(Livre::id).toList()));
        verifier("Étape 3 : charger les deux catalogues en parallèle, en moins de 180 ms",
                dureeMs < 180);

        // Étape 4
        List<String> noms = IntStream.range(0, 200).mapToObj(numero -> "lecteur-" + numero).toList();
        debut = System.nanoTime();
        Map<String, List<Recommandation>> parLecteur = Mediatheque.recommanderATous(noms, tous);
        dureeMs = (System.nanoTime() - debut) / 1_000_000;
        System.out.println("Durée mesurée : " + dureeMs + " ms pour 200 fiches de 50 ms.");
        verifier("Étape 4 : une liste par lecteur, dans l'ordre des noms",
                noms.equals(List.copyOf(parLecteur.keySet()))
                        && parLecteur.values().stream().allMatch(liste -> liste.size() == 2));
        verifier("Étape 4 : traiter les 200 lecteurs en moins d'une seconde",
                parLecteur.size() == 200 && dureeMs < 1000);

        // Étape 5
        List<Recommandation> cinq = IntStream.range(0, 5)
                .mapToObj(numero -> new Recommandation(Sources.DUNE, 5 - numero, "test"))
                .toList();
        verifier("Étape 5 : découper cinq recommandations en pages de deux, la dernière incomplète",
                Mediatheque.pages(cinq, 2).stream().map(List::size).toList().equals(List.of(2, 2, 1)));

        conclure("Synthèse des nouveautés");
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
