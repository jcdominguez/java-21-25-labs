package training.mediatheque;

import java.util.Set;

record Livre(String id, String titre, String auteur, String genre, double note) {
}

/// `lus` contient les identifiants des livres déjà lus.
record Lecteur(String nom, Set<String> genresPreferes, Set<String> lus) {
}

record Recommandation(Livre livre, double score, String raison) {
}

/// Les trois façons de recommander. La liste est arrêtée.
sealed interface Strategie permits ParGenre, ParNote, ParAuteur {
}

record ParGenre(Set<String> genres) implements Strategie {
}

record ParNote(double minimum) implements Strategie {
}

record ParAuteur(String auteur) implements Strategie {
}
