package training.config;

/// Une ligne d'un fichier de configuration : un paramètre `clé=valeur`,
/// un commentaire, ou une ligne vide.
sealed interface Ligne permits Parametre, Commentaire, LigneVide {
}

record Parametre(String cle, String valeur) implements Ligne {
}

record Commentaire(String texte) implements Ligne {
}

record LigneVide() implements Ligne {
}
