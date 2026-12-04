package training.tableau;

public final class AfficheurTest {
    private static int echecs = 0;

    public static void main(String[] args) {
        verifier("Afficher un entier négatif",
                "entier négatif : -3".equals(Afficheur.afficher(-3)));
        verifier("Afficher un entier positif",
                "entier : 42".equals(Afficheur.afficher(42)));
        verifier("Afficher un texte",
                "texte : bonjour".equals(Afficheur.afficher("bonjour")));
        verifier("Signaler un texte vide ou fait d'espaces",
                "texte vide".equals(Afficheur.afficher("   ")));
        verifier("Afficher une mesure avec son unité",
                "21.5 °C".equals(Afficheur.afficher(new Mesure(21.5, "°C"))));
        verifier("Répondre « valeur inconnue » pour un autre type",
                "valeur inconnue".equals(Afficheur.afficher(3.14)));
        verifier("Répondre « valeur inconnue » pour null",
                "valeur inconnue".equals(afficherSansPlanter(null)));
        conclure("Switch sur un type ouvert");
    }

    /// Un `switch` qui lève une exception sur `null` doit afficher `ÉCHEC`,
    /// pas interrompre le test.
    private static String afficherSansPlanter(Object valeur) {
        try {
            return Afficheur.afficher(valeur);
        } catch (NullPointerException _) {
            return "NullPointerException";
        }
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
