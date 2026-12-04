package training.mediatheque;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.StructuredTaskScope;
import java.util.concurrent.StructuredTaskScope.Subtask;
import java.util.stream.Gatherers;

/// Une médiathèque recommande des livres à ses lecteurs.
final class Mediatheque {

    /// Variante B : les deux chargements vivent et meurent ensemble.
    /// Si l'un échoue, l'autre est annulé et `join` lève l'exception.
    static List<Livre> chargerCatalogue() {
        try (var scope = StructuredTaskScope.open()) {
            Subtask<List<Livre>> local = scope.fork(Sources::catalogueLocal);
            Subtask<List<Livre>> partenaire = scope.fork(Sources::cataloguePartenaire);
            scope.join();
            return fusionner(local.get(), partenaire.get());
        } catch (InterruptedException interruption) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Chargement interrompu", interruption);
        }
    }

    static Recommandation evaluer(Livre livre, Strategie strategie) {
        return switch (strategie) {
            case ParGenre(Set<String> genres) when genres.contains(livre.genre()) ->
                    new Recommandation(livre, livre.note(), "genre " + livre.genre());
            case ParNote(double minimum) when livre.note() >= minimum ->
                    new Recommandation(livre, livre.note(), "note " + livre.note());
            case ParAuteur(String auteur) when auteur.equals(livre.auteur()) ->
                    new Recommandation(livre, livre.note(), "auteur " + auteur);
            case ParGenre _, ParNote _, ParAuteur _ -> new Recommandation(livre, 0, "écarté");
        };
    }

    static List<Recommandation> recommander(Lecteur lecteur, List<Livre> catalogue, Strategie strategie) {
        return catalogue.stream()
                .filter(livre -> !lecteur.lus().contains(livre.id()))
                .map(livre -> evaluer(livre, strategie))
                .filter(recommandation -> recommandation.score() > 0)
                .sorted(Comparator.comparingDouble(Recommandation::score).reversed())
                .toList();
    }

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

    /// Chaque tâche attend la fiche de son lecteur : c'est l'attente qui
    /// justifie un thread virtuel par tâche.
    static Map<String, List<Recommandation>> recommanderATous(List<String> noms, List<Livre> catalogue) {
        try (var executeur = Executors.newVirtualThreadPerTaskExecutor()) {
            Map<String, Future<List<Recommandation>>> enCours = new LinkedHashMap<>();
            for (String nom : noms) {
                enCours.put(nom, executeur.submit(() -> {
                    Lecteur lecteur = Sources.fiche(nom);
                    return recommander(lecteur, catalogue, new ParGenre(lecteur.genresPreferes()));
                }));
            }
            Map<String, List<Recommandation>> resultats = new LinkedHashMap<>();
            for (var entree : enCours.entrySet()) {
                resultats.put(entree.getKey(), entree.getValue().get());
            }
            return resultats;
        } catch (InterruptedException interruption) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Recommandations interrompues", interruption);
        } catch (ExecutionException echec) {
            throw new IllegalStateException("Recommandations en échec", echec);
        }
    }

    static List<List<Recommandation>> pages(List<Recommandation> recommandations, int taille) {
        return recommandations.stream()
                .gather(Gatherers.windowFixed(taille))
                .toList();
    }
}
