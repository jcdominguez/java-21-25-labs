package training.historique;

import java.util.List;

public final class HistoriqueTest {
    private static int echecs = 0;

    public static void main(String[] args) {
        verifier("Compter deux visites de la même page",
                visites().nombreDeVisites("accueil") == 2);
        verifier("Placer la page revisitée en dernier",
                "accueil".equals(visites().derniere()));
        verifier("Trouver la page visitée il y a le plus longtemps",
                "contact".equals(visites().plusAncienne()));

        Historique historique = visites();
        verifier("Oublier la page la plus ancienne et la renvoyer",
                "contact".equals(historique.oublierPlusAncienne())
                        && "tarifs".equals(historique.plusAncienne()));

        verifier("Lister les pages de la plus récente à la plus ancienne",
                List.of("accueil", "tarifs", "contact").equals(visites().plusRecentesDAbord()));
        conclure("Table associative séquencée");
    }

    /// accueil, contact, tarifs, puis accueil à nouveau.
    private static Historique visites() {
        Historique historique = new Historique();
        historique.visiter("accueil");
        historique.visiter("contact");
        historique.visiter("tarifs");
        historique.visiter("accueil");
        return historique;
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
