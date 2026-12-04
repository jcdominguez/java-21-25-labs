package training.journal;

/// Ce qui arrive au compte d'un utilisateur. La liste est arrêtée.
sealed interface Evenement permits Connexion, Deconnexion, EchecConnexion {
}

record Connexion(String utilisateur) implements Evenement {
}

record Deconnexion(String utilisateur, int minutes) implements Evenement {
}

/// `tentative` compte les échecs consécutifs : 1 au premier échec.
record EchecConnexion(String utilisateur, int tentative) implements Evenement {
    // À écrire : refuser une tentative inférieure à 1.
}
