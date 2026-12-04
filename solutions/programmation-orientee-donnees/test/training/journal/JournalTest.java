package training.journal;

import java.util.List;

public final class JournalTest {
    private static int echecs = 0;

    public static void main(String[] args) {
        verifier("Décrire une connexion",
                "connexion : alice".equals(Journal.decrire(new Connexion("alice"))));
        verifier("Décrire une déconnexion avec sa durée",
                "déconnexion : alice après 30 min".equals(Journal.decrire(new Deconnexion("alice", 30))));
        verifier("Décrire un premier échec",
                "échec : bob".equals(Journal.decrire(new EchecConnexion("bob", 1))));
        verifier("Lever une alerte à partir de trois échecs",
                "alerte : bob, 3 échecs".equals(Journal.decrire(new EchecConnexion("bob", 3))));

        List<Evenement> journal = List.of(
                new Connexion("alice"), new Deconnexion("alice", 30),
                new Connexion("bob"), new Deconnexion("bob", 5),
                new Connexion("alice"), new Deconnexion("alice", 12));
        verifier("Totaliser les minutes de session d'un utilisateur",
                Journal.minutesDeSession(journal, "alice") == 42);

        boolean refusee;
        try {
            new EchecConnexion("carol", 0);
            refusee = false;
        } catch (IllegalArgumentException _) {
            refusee = true;
        }
        verifier("Refuser un échec de connexion dont la tentative vaut 0", refusee);
        conclure("Programmation orientée données");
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
