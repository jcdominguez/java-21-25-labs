package training.tableau;

/// Le tableau de bord reçoit des valeurs de types variés et les met en forme.
final class Afficheur {

    /// Écrit avant Java 21 : une cascade de tests de type suivis d'un cast.
    static String afficher(Object valeur) {
        if (valeur instanceof Integer) {
            Integer entier = (Integer) valeur;
            if (entier < 0) {
                return "entier négatif : " + entier;
            }
            return "entier : " + entier;
        }
        if (valeur instanceof String) {
            String texte = (String) valeur;
            return "texte : " + texte;
        }
        return "valeur inconnue";
    }
}
