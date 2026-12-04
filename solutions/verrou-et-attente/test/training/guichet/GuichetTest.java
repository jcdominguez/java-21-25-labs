package training.guichet;

public final class GuichetTest {
    private static int echecs = 0;

    public static void main(String[] args) {
        var guichet = new Guichet();
        long debut = System.nanoTime();
        guichet.traiterTout(100);
        long dureeMs = (System.nanoTime() - debut) / 1_000_000;

        System.out.println("Durée mesurée : " + dureeMs + " ms pour 100 demandes de 50 ms.");

        verifier("Compter les 100 demandes traitées",
                guichet.traitees() == 100);
        verifier("Traiter les 100 demandes en moins d'une seconde",
                dureeMs < 1000);
        conclure("Verrou et attente");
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
