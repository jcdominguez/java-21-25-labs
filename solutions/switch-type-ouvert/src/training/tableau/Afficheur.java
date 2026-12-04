package training.tableau;

/// Le tableau de bord reçoit des valeurs de types variés et les met en forme.
final class Afficheur {

    /// `Object` n'est pas une hiérarchie fermée : la branche `default` est
    /// obligatoire. `default` ne reçoit pas `null` : `case null` le rejoint.
    static String afficher(Object valeur) {
        return switch (valeur) {
            case Integer entier when entier < 0 -> "entier négatif : " + entier;
            case Integer entier -> "entier : " + entier;
            case String texte when texte.isBlank() -> "texte vide";
            case String texte -> "texte : " + texte;
            case Mesure(double nombre, String unite) -> nombre + " " + unite;
            case null, default -> "valeur inconnue";
        };
    }
}
