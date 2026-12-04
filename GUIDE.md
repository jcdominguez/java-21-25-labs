> [!NOTE]
> **Guide stagiaire**
> Guide à suivre pendant la séance ou à rejouer seul ensuite. Il présente les mécanismes dans l'ordre de la formation et porte les manipulations de chaque TP, avec le code à copier dans l'étape qui l'emploie ; quand un TP fait écrire le code, son corrigé se trouve à la fin du chapitre.

# Avant de commencer

## Ce dont vous avez besoin

Un JDK 25 installé, un éditeur capable d'ouvrir des sources Java, et Git.

Vérifiez votre version :

```
java -version
```

Puis :

```
javac -version
```

Les deux doivent afficher une version 25. Si `javac` répond autre chose que `java`, c'est que votre terminal utilise deux JDK différents : corrigez cela avant d'aller plus loin, sinon les erreurs de compilation des prochaines étapes ne seront pas celles décrites ici.

## Le rituel des exercices

Les exercices avec test contiennent `src/` et `test/`. On compile les deux ensemble, puis on lance la classe de test. `javadoc-markdown` contient seulement `src/` ; `fichiers-source-compacts` contient directement `Bienvenue.java`.

Depuis la racine du dépôt, placez-vous dans le dossier du sujet, par exemple :

```
cd exercices/pattern-matching-switch
```

Compilez :

```
javac -d out src/training/shapes/*.java test/training/shapes/*.java
```

Lancez, **sans aucune option** :

```
java -cp out training.shapes.ShapeDescriberTest
```

Le test affiche une ligne par vérification :

```text
OK    Décrire un cercle
ÉCHEC Décrire un triangle
1 vérification(s) en échec
```

> [!TIP]
> **Le test est votre énoncé**
> Chaque ligne `ÉCHEC` nomme un comportement à obtenir. La consigne détaillée reste dans la séquence du Guide : certains choix de syntaxe se vérifient à la relecture. La dernière ligne annonce `exercice validé` ou `validé` selon le sujet. Relancez le test après chaque modification.

Deux sujets n'ont pas de test Java : `javadoc-markdown` se vérifie sur la documentation produite et sa source ; `fichiers-source-compacts` se vérifie par l'exécution et l'affichage. `imports-de-modules` possède bien un test : il faut d'abord réparer ses imports pour pouvoir le compiler.

**Avant de continuer** : après une compilation en erreur, ne lancez pas `java -cp out ...` ; le dossier `out` peut contenir d'anciennes classes. Corrigez, puis recompilez avec succès avant de relancer.

# TP - Préparer son poste

## Récupérer le code

Tout le code de la formation est dans un dépôt public :

```
git clone https://github.com/jcdominguez/java-21-25-labs.git
```

Puis placez-vous dedans :

```
cd java-21-25-labs
```

Une fois le clone fait, aucun accès réseau n'est nécessaire pendant les exercices.

Les commandes ci-dessous se lancent dans un terminal de type Bash ou zsh, ou Git Bash sous Windows. Le terminal fait foi si l'éditeur signale une erreur différente.

**Dossier courant** : chaque chemin `exercices/...`, `solutions/...` ou `demos/...` part de la racine `java-21-25-labs`. Avant de changer de sujet, revenez à cette racine. Depuis un dossier `exercices/<sujet>` ou `solutions/<sujet>` :

```
cd ../..
```

Pour les petits fichiers de démonstration à saisir dans le Guide, créez depuis la racine un dossier de travail distinct :

```
mkdir -p essais-guide
```

Les classes de ces fichiers sont complètes quand il est demandé de les exécuter ; les autres blocs sont signalés comme fragments ou exemples à lire.

## Les trois commandes Git dont vous aurez besoin

Cette formation porte sur Java, pas sur Git. Trois commandes suffisent, les voici toutes ensemble une fois pour toutes.

Récupérer le code, une seule fois :

```
git clone https://github.com/jcdominguez/java-21-25-labs.git
```

Depuis la racine du dépôt, mettre les modifications des fichiers suivis de côté, pour les retrouver ensuite avec `git stash pop` :

```
git stash
```

Cette commande ne sauvegarde pas les nouveaux fichiers non suivis, notamment ceux créés dans `essais-guide/`. Conservez-les séparément si nécessaire. Le stash porte sur le dépôt, même lancé depuis un sous-dossier.

Repartir de l'état enregistré dans l'index, en **jetant** les modifications non indexées des fichiers suivis sous le dossier courant (sans `git add` pendant ces exercices, c'est le code de départ) :

```
git restore .
```

> [!WARNING]
> **`git restore .` ne demande pas confirmation**
> Cette commande écrase vos fichiers avec la version enregistrée. Tout ce que vous avez modifié sans l'avoir mis de côté est perdu, sans corbeille et sans retour possible. Utilisez `git stash` si vous voulez garder votre travail.

Depuis la racine, `git restore .` touche tous les exercices ; depuis `exercices/<sujet>`, seulement ce sujet. Les nouveaux fichiers non suivis ne sont pas supprimés.

Vous n'aurez pas besoin de changer de branche : chaque sujet a **son propre dossier**, et son corrigé vous attend dans `solutions/`.

## Ouvrir le projet dans IntelliJ

Le dépôt n'a ni Maven ni Gradle. IntelliJ n'a donc aucun fichier de configuration à lire, et ne devine que partiellement.

**Ouvrez le dossier de l'exercice, pas la racine du dépôt.** Chaque sujet a sa copie du code dans `exercices/` et dans `solutions/` : en ouvrant la racine, IntelliJ voit des classes en double et ne sait plus laquelle exécuter.

Trois réglages à l'ouverture :

1. `Project Structure` (Cmd+;), onglet `Project` : `SDK` sur le JDK 25 et `Language level` sur 25. Sans cela, les record patterns sont soulignés en rouge alors que le code est correct.
2. Quand `src` existe, clic droit sur `src`, `Mark Directory as` → `Sources Root`.
3. Quand `test` existe, clic droit sur `test`, `Mark Directory as` → `Test Sources Root`.

> [!WARNING]
> **Aucune flèche verte sur les classes de `src`, et c'est voulu**
> Dans les exercices avec test, les classes métier de `src` n'ont pas de `main`. Le point d'entrée est la classe de test. Pour la Javadoc et le fichier source compact, utilisez leur commande dédiée ci-dessous.

Configuration d'exécution : `Application`, classe principale celle du test, aucune option VM.

### Dépannage

| Symptôme | Cause à vérifier | Action |
|---|---|---|
| `java` et `javac` annoncent des versions différentes | Outils issus de JDK différents | Sélectionner le même JDK 25 pour les deux, puis rouvrir le terminal |
| Le compilateur ne trouve pas `src/training/...` | Mauvais dossier courant | Revenir à la racine puis entrer dans le dossier indiqué par la séquence |
| L'IDE voit des classes en double | Racine du dépôt ouverte avec exercices et solutions | Ouvrir seulement le dossier du sujet |
| Imports de modules : `cannot find symbol` au départ | Imports volontairement retirés | Ajouter l'import demandé, recompiler, puis lancer le test |
| Le test semble ignorer une modification après une erreur de compilation | Anciennes classes encore présentes dans `out` | Obtenir une compilation réussie avant de relancer |

## Lancer un premier test

Depuis la racine du dépôt :

```
cd exercices/pattern-matching-switch
```

```
javac -d out src/training/shapes/*.java test/training/shapes/*.java
```

```
java -cp out training.shapes.ShapeDescriberTest
```

Vous obtenez :

```text
OK    Décrire un cercle
OK    Décrire un carré
OK    Décrire un rectangle
ÉCHEC Décrire un triangle
ÉCHEC Signaler un carré de côté nul
2 vérification(s) en échec
```

Les deux lignes `ÉCHEC` sont normales : c'est le TP suivant qui les fait passer. Ce qui compte ici, c'est que le test se compile et se lance avec le JDK 25. Revenez à la racine du dépôt :

```
cd ../..
```

# TP - Pattern matching pour switch

Ce TP déroule le rituel en entier, et donne le code à chaque étape. Les TP suivants se travaillent de la même façon ; quand ils font écrire le code, leur corrigé se trouve à la fin du chapitre.

Depuis la racine du dépôt :

```
cd exercices/pattern-matching-switch
```

**Fichier à modifier** : `src/training/shapes/ShapeDescriber.java`.

## Étape 1, lire le test avant le code

Dans ce dossier, compilez :

```
javac -d out src/training/shapes/*.java test/training/shapes/*.java
```

Puis lancez :

```
java -cp out training.shapes.ShapeDescriberTest
```

Vous obtenez ceci :

```text
OK    Décrire un cercle
OK    Décrire un carré
OK    Décrire un rectangle
ÉCHEC Décrire un triangle
ÉCHEC Signaler un carré de côté nul
2 vérification(s) en échec
```

Trois lignes passent déjà. Elles ne sont pas un cadeau : elles garantissent que votre réécriture ne cassera pas ce qui marchait.

## Étape 2, la hiérarchie fermée

Ouvrez `src/training/shapes/Shape.java` :

```java
sealed interface Shape permits Circle, Square, Rectangle, Triangle {
}

record Circle(double radius) implements Shape {
}
```

`sealed` borne les implémentations directes à la liste `permits`. Ici, toutes sont des records, donc finales : aucune autre forme ne peut se glisser dans la hiérarchie. Retenez cette fermeture, c'est elle qui rend possible tout ce qui suit.

> [!NOTE]
> **`sealed` n'est pas au programme**
> Il date de Java 17, et sert ici de **terrain**. Le sujet des deux jours, c'est ce que le `switch` sait en faire depuis Java 21.

## Étape 3, du `if instanceof` au `switch`

Ouvrez `src/training/shapes/ShapeDescriber.java`. Le code de départ est une chaîne de tests de type qui se termine par un repli :

```java
if (shape instanceof Circle circle) {
    return "cercle de rayon " + circle.radius();
}
// ... et à la fin :
return "forme inconnue";
```

C'est ce repli le défaut : le triangle est oublié, et personne n'est prévenu. Le test le constate, la compilation non.

Remplacez le corps de `describe(Shape shape)` par ce `switch` ; conservez la classe, la signature de méthode et le `package` :

```java
return switch (shape) {
    case Circle circle -> "cercle de rayon " + circle.radius();
    case Square square -> "carré de côté " + square.side();
    case Rectangle rectangle ->
            "rectangle " + rectangle.width() + " x " + rectangle.height();
    case Triangle triangle -> "triangle de base " + triangle.base();
};
```

Recompilez puis relancez : quatre lignes vertes, et toujours un échec intentionnel pour le carré de côté nul.

> [!NOTE]
> **Question : Pourquoi ça compile sans `default` ?**
> Parce que `Shape` est `sealed`. Le compilateur connaît la liste complète des types autorisés par le `permits`, vérifie que le `switch` les traite tous, et ne réclame donc aucun cas par défaut.

## Étape 4, un cas particulier avant le cas général

Il reste une ligne rouge : un carré de côté nul doit répondre `carré dégénéré`. Ajoutez une garde avec `when`, **avant** le cas général :

```java
case Square square when square.side() == 0 -> "carré dégénéré";
case Circle circle -> "cercle de rayon " + circle.radius();
case Square square -> "carré de côté " + square.side();
```

L'ordre décide : les `case` sont évalués de haut en bas. Placé après `case Square square`, qui recouvre déjà tous les carrés, le cas gardé serait refusé par le compilateur :

```text
error: this case label is dominated by a preceding case label
```

Relancez. `Pattern matching pour switch : exercice validé`.

## Étape 5, constater ce que le filet protège

Une dernière manipulation, à faire et à défaire. Ajoutez une cinquième forme dans `Shape.java` :

```java
sealed interface Shape permits Circle, Square, Rectangle, Triangle, Ellipse {
}

record Ellipse(double a, double b) implements Shape {
}
```

Recompilez. **La compilation échoue**, à l'endroit exact où une décision manque :

```text
error: the switch expression does not cover all possible input values
```

C'est le comportement recherché. Maintenant ajoutez `default -> "forme inconnue";` comme dernière branche, après les `case` : la compilation repasse au vert, et vous venez d'éteindre le filet. Le prochain oubli ne se verra plus qu'à l'exécution.

Retirez uniquement la branche `default`, `Ellipse` du `permits` et la déclaration du record `Ellipse`. Conservez les quatre records existants et votre `switch` corrigé ; recompilez et relancez pour retrouver la validation.

Pour recommencer volontairement tout le sujet depuis son état initial, la commande suivante est une autre possibilité, mais elle efface aussi votre solution. Lancez-la seulement depuis `exercices/pattern-matching-switch` :

```
git restore .
```

> [!TIP]
> **Ce qu'il faut retenir**
> - `sealed` arrête la liste des types possibles, et c'est cette liste qui rend le `switch` vérifiable.
> - Sur une hiérarchie fermée, un `switch` complet se passe de `default`, et l'ajout d'un type casse la compilation à l'endroit exact où une décision manque.
> - Ajouter un `default` sur une hiérarchie fermée éteint ce filet : le cas oublié devient un comportement silencieux à l'exécution.
> - Dans un `switch`, l'ordre des `case` décide : le cas particulier passe avant le cas général qui le recouvre.

# TP - Record patterns

`Segment` contient deux `Point`, et `SegmentDescriber.describe` qualifie un segment à partir de ses coordonnées. Deux records, une classe, rien d'autre à connaître.

Un pattern de type comme `case Segment segment` donne accès à l'objet entier. Pour tester ses composants, il faut encore appeler `segment.start().x()`, etc. Un record pattern relie directement des noms aux composants déclarés dans le record : `Point(int x, int y)` extrait les deux coordonnées. En imbriquant deux patterns `Point` dans `Segment(...)`, on extrait les deux extrémités dans une seule branche.

**À observer** : `Segment(Point(0, 3), Point(5, 3))` est horizontal parce que ses ordonnées sont égales. Si les deux coordonnées coïncident, le segment est un point ; ce cas doit être reconnu avant le cas horizontal.

Depuis la racine du dépôt :

```
cd exercices/record-patterns
```

**Fichier à modifier** : `src/training/geometry/SegmentDescriber.java`.

```
javac -d out src/training/geometry/*.java test/training/geometry/*.java
```

```
java -cp out training.geometry.SegmentDescriberTest
```

Au premier lancement :

```text
OK    Reconnaître un segment horizontal
OK    Reconnaître un segment vertical
ÉCHEC Reconnaître un segment réduit à un point
ÉCHEC Reconnaître un segment oblique
OK    Refuser ce qui n'est pas un segment
```

Le travail : récrire `describe` avec des record patterns imbriqués, en ajoutant les deux cas manquants. Un segment dont les deux extrémités coïncident est un `point unique`, un segment ni horizontal ni vertical est `oblique`.

> [!WARNING]
> **Ici la nouveauté n'est pas nécessaire, elle est plus lisible**
> Tout cet exercice se résout sans record pattern, à coups d'accesseurs. Le test vérifie donc le **comportement**, pas la forme. C'est la relecture qui juge la forme, et c'est le sujet du débriefing.

**Algorithme en français** : reconnaître d'abord un segment réduit à un point, puis un segment horizontal, vertical ou oblique ; traiter enfin ce qui n'est pas un segment.

**Avant de continuer** : la dernière ligne doit afficher `Record patterns : exercice validé`. La branche du point unique doit précéder celles qui ne comparent qu'une coordonnée.

> [!TIP]
> **Ce qu'il faut retenir**
> - Un record pattern reconnaît le type et extrait ses composants en une construction.
> - Les patterns peuvent s'imbriquer pour parcourir plusieurs records.
> - Les cas les plus précis doivent précéder ceux qui les recouvrent.
> - Le test vérifie ici le résultat ; la relecture vérifie l'usage réel des record patterns.

Source : [JEP 440, Record Patterns](https://openjdk.org/jeps/440).

## Corrigé - TP - Record patterns

[Solution complète dans le dépôt](solutions/record-patterns/)

**Emplacement** : `src/training/geometry/SegmentDescriber.java`, depuis `exercices/record-patterns`. Les fragments ci-dessous remplacent les éléments nommés ; conservez le reste du fichier. Pour relancer la vérification, utilisez les commandes du début du chapitre. Pour tester directement la solution fournie, revenez à la racine, entrez dans `solutions/record-patterns`, puis utilisez les mêmes commandes.

L'ordre des `case` est le piège : un segment réduit à un point est aussi horizontal **et** vertical. Son cas doit venir en premier, sinon il est capté avant d'être testé.

```java
String describe(Object value) {
    return switch (value) {
        case Segment(Point(int x1, int y1), Point(int x2, int y2))
                when x1 == x2 && y1 == y2 -> "point unique";
        case Segment(Point(int x1, int y1), Point(int x2, int y2))
                when y1 == y2 -> "horizontal";
        case Segment(Point(int x1, int y1), Point(int x2, int y2))
                when x1 == x2 -> "vertical";
        case Segment segment -> "oblique";
        default -> "pas un segment";
    };
}
```

`default` couvre ici les objets qui ne sont pas des segments. Une branche générale est nécessaire à la couverture de `Object`. Sans `case null`, une valeur `null` provoque une `NullPointerException`.

Le code de départ rendait `pas un segment` pour `null` ; le test fourni ne couvre pas cette entrée. Pour conserver aussi ce comportement, ajoutez `case null -> "pas un segment";` avant les autres branches. Le corrigé du dépôt illustre le traitement des entrées non nulles testées.

Les branches `horizontal` et `vertical` déclarent quatre coordonnées mais n'en utilisent que deux. Les variables et patterns anonymes permettent d'ignorer les coordonnées inutilisées avec `_`.

# TP - Collections séquencées

`WaitingLine` est une file d'attente de tickets. Les tickets sont uniques et conservés dans leur ordre d'arrivée, d'où le `LinkedHashSet`. C'est tout ce qu'il y a à savoir pour commencer.

Depuis la racine du dépôt :

```
cd exercices/collections-sequencees
```

**Fichier à modifier** : `src/training/sequenced/WaitingLine.java`.

```
javac -d out src/training/sequenced/*.java test/training/sequenced/*.java
```

```
java -cp out training.sequenced.WaitingLineTest
```

Au premier lancement :

```text
ÉCHEC Placer un ticket prioritaire en tête de file
ÉCHEC Retirer le premier ticket et le retourner
ÉCHEC Rendre la file du plus récent au plus ancien
3 vérification(s) en échec
```

Trois méthodes sont à écrire : `pushToFront`, `serveNext` et `newestFirst`.

Ajoutez l'import `java.util.SequencedSet` en remplaçant l'import devenu inutile de `java.util.Set`. Gardez `LinkedHashSet` comme implémentation ; le changement porte sur le type déclaré du champ et les corps des méthodes.

Une indication, et elle porte tout l'exercice : le champ est déclaré `Set<String>`, et `Set` ne porte aucune notion d'ordre de rencontre. Cherchez la méthode sur le bon type avant de l'écrire à la main.

Deux méthodes existantes, `first()` et `last()`, montrent ce qu'il fallait écrire avant Java 21. Les simplifier est un bonus, que le test ne vérifie pas.

**Algorithme en français** : exposer le champ comme une collection séquencée, ajouter en tête avec l'opération dédiée, retirer le premier élément, puis copier la vue inversée dans une liste stable.

**Avant de continuer** : la dernière ligne doit afficher `Collections séquencées : exercice validé`. Expliquez pourquoi le type déclaré du champ donne accès à ces méthodes et pourquoi la sortie est copiée.

> [!TIP]
> **Ce qu'il faut retenir**
> - Le type déclaré décide des opérations visibles.
> - Les interfaces séquencées unifient premier élément, dernier élément et ordre inverse.
> - `reversed()` rend une vue ; une copie est utile lorsque le résultat doit rester indépendant.

Source : [JEP 431, Sequenced Collections](https://openjdk.org/jeps/431).

## Corrigé - TP - Collections séquencées

[Solution complète dans le dépôt](solutions/collections-sequencees/)

**Emplacement** : `src/training/sequenced/WaitingLine.java`, depuis `exercices/collections-sequencees`. Les fragments ci-dessous remplacent les éléments nommés ; conservez le reste du fichier. Pour relancer la vérification, utilisez les commandes du début du chapitre. Pour tester directement la solution fournie, revenez à la racine, entrez dans `solutions/collections-sequencees`, puis utilisez les mêmes commandes.

Le geste décisif est le premier : changer le type déclaré du champ. `LinkedHashSet` implémente `SequencedSet` depuis Java 21, mais tant que le champ est vu comme un `Set`, aucune de ces méthodes n'est visible.

Remplacez aussi `import java.util.Set;` par `import java.util.SequencedSet;`. Le bloc suivant remplace le champ et les trois méthodes demandées dans `WaitingLine`.

```java
private final SequencedSet<String> tickets = new LinkedHashSet<>();

void pushToFront(String ticket) {
    tickets.addFirst(ticket);
}

String serveNext() {
    return tickets.removeFirst();
}

List<String> newestFirst() {
    return List.copyOf(tickets.reversed());
}
```

Et le bonus, deux boucles qui disparaissent :

```java
String first() {
    return tickets.getFirst();
}

String last() {
    return tickets.getLast();
}
```

`List.copyOf` est là pour figer le résultat : `reversed()` rend une vue, qui suivrait les modifications ultérieures de la file.

Le bonus change aussi l'exception sur une file vide : `getFirst()` et `getLast()` lèvent `NoSuchElementException`, alors que les méthodes initiales levaient `IllegalStateException`. Le test fourni ne couvre pas ce contrat. Si vous devez conserver l'exception d'origine, ajoutez une vérification `tickets.isEmpty()` qui lève `IllegalStateException("File vide")` avant l'accès.

# TP - Javadoc Markdown

`Temperature` est documentée en Javadoc classique : `<p>`, `<ul>`, `<li>`, `<a href>` et `{@code}`. La récrire en commentaires `///` et en Markdown.

Depuis la racine du dépôt :

```
cd exercices/javadoc-markdown
```

**Fichier à modifier** : `src/training/docs/Temperature.java`.

Générez la documentation **avant** de toucher au fichier :

```
javadoc -d apidocs src/training/docs/Temperature.java
```

Ouvrez `apidocs/training/docs/Temperature.html`, puis récrivez les commentaires et régénérez.

> [!WARNING]
> **Ici le résultat ne change pas, et c'est la leçon**
> La documentation doit conserver le même sens : liste des deux échelles, lien, mots en code et descriptions des paramètres. Le HTML n'est pas garanti identique octet par octet. La relecture juge la lisibilité de la source ; la page produite et des contrôles de ses éléments vérifient le résultat.

Une fois la conversion faite, essayez le piège : remettez une liste Markdown dans un commentaire `/** */`, régénérez, et regardez le HTML.

**À observer** : les tirets de cette liste ne produisent plus une liste HTML structurée. Remettez ensuite les commentaires `///` et régénérez pour conserver la version correcte. Préservez la méthode de conversion, ses accolades et sa formule : seul le commentaire change.

**Algorithme en français** : produire d'abord la référence HTML, convertir chaque commentaire `/** */` en `///`, remplacer les balises HTML par leur équivalent Markdown, régénérer, puis comparer les deux pages.

> [!TIP]
> **Ce qu'il faut retenir**
> - `///` active le Markdown dans les commentaires de documentation.
> - Les tags Javadoc comme `@param` et `@return` restent disponibles.
> - Le bénéfice se mesure dans la source ; le HTML produit doit conserver le sens.

Source : [JEP 467, Markdown Documentation Comments](https://openjdk.org/jeps/467).

## Corrigé - TP - Javadoc Markdown

[Solution complète dans le dépôt](solutions/javadoc-markdown/)

**Emplacement** : `src/training/docs/Temperature.java`, depuis `exercices/javadoc-markdown`. Les fragments ci-dessous remplacent les éléments nommés ; conservez le reste du fichier. Pour relancer la vérification, utilisez les commandes du début du chapitre. Pour tester directement la solution fournie, revenez à la racine, entrez dans `solutions/javadoc-markdown`, puis utilisez les mêmes commandes.

```java
/// Convertit des températures.
///
/// Les échelles gérées sont les suivantes :
///
/// - Celsius
/// - Fahrenheit
///
/// Voir [la page Wikipedia](https://fr.wikipedia.org/wiki/Degr%C3%A9_Celsius)
/// pour les définitions.
public final class Temperature {

    /// Convertit des degrés `Celsius` en `Fahrenheit`.
    ///
    /// @param celsius la température en degrés Celsius
    /// @return la température en degrés Fahrenheit
    public double toFahrenheit(double celsius) {
        return celsius * 9 / 5 + 32;
    }
}
```

Les balises `@param` et `@return` ne changent pas : le Markdown remplace le HTML, pas les tags Javadoc.

Et le piège : une liste Markdown dans un commentaire `/** */` n'est pas interprétée, elle sort telle quelle dans le HTML.

# TP - Fichiers source compacts

`Bienvenue.java` ne contient qu'un commentaire. Écrivez le programme qui affiche exactement `Bonjour depuis un fichier source compact`, sous trois contraintes : aucune classe déclarée, pas de `main` statique ni de paramètre `String[] args`, aucun `import`.

Depuis la racine du dépôt :

```
cd exercices/fichiers-source-compacts
```

**Fichier à modifier** : `Bienvenue.java`.

Le lanceur compile le fichier en mémoire puis l'exécute, sans étape `javac` séparée :

```
java Bienvenue.java
```

En l'état, le fichier répond :

```text
error: no class declared in source file
```

**Algorithme en français** : déclarer une méthode `main` d'instance sans argument, puis afficher le message avec `IO.println`. Relancer directement le fichier source.

> [!TIP]
> **Ce qu'il faut retenir**
> - Java 25 permet un petit programme sans déclaration explicite de classe.
> - La méthode `main` peut être une méthode d'instance sans argument.
> - Cette forme vise l'apprentissage et les programmes compacts ; elle n'oblige pas à récrire les applications existantes.

Source : [JEP 512, Compact Source Files and Instance Main Methods](https://openjdk.org/jeps/512).

## Corrigé - TP - Fichiers source compacts

[Solution complète dans le dépôt](solutions/fichiers-source-compacts/)

**Emplacement** : `Bienvenue.java`, depuis `exercices/fichiers-source-compacts`. Les fragments ci-dessous remplacent les éléments nommés ; conservez le reste du fichier. Pour relancer la vérification, utilisez les commandes du début du chapitre. Pour tester directement la solution fournie, revenez à la racine, entrez dans `solutions/fichiers-source-compacts`, puis utilisez les mêmes commandes.

```java
void main() {
    IO.println("Bonjour depuis un fichier source compact");
}
```

Cette forme est finale en Java 25 ; des formes antérieures ont existé en preview. La classe est implicite et `main` est une méthode d'instance sans argument. `IO` appartient au package `java.lang`, importé implicitement dans tout fichier source Java. Les fichiers compacts importent en plus implicitement le module `java.base` ; cela rend par exemple `List` utilisable sans import explicite. Les méthodes de `IO` ne sont pas importées statiquement : on écrit bien `IO.println(...)`.

# TP - Imports de modules

`Inventaire` utilise `List`, `ArrayList`, `Map` et `HashMap`, et ses imports ont été retirés. Rétablissez-les en **une seule déclaration**, sans nommer aucun type.

Depuis la racine du dépôt :

```
cd exercices/imports-de-modules
```

**Fichier à modifier** : `src/training/modules/Inventaire.java`.

```
javac -d out src/training/modules/*.java test/training/modules/*.java
```

En l'état, la compilation s'arrête :

```text
src/training/modules/Inventaire.java:10: error: cannot find symbol
        List<String> articles = new ArrayList<>();
        ^
  symbol:   class List
```

C'est le premier juge de cet exercice : le **compilateur** vérifie la visibilité des types. Ajoutez la déclaration dans `Inventaire.java`, après le `package`, puis relancez la compilation précédente. Une fois celle-ci réussie, le test vérifie le comportement :

```
java -cp out training.modules.InventaireTest
```

Résultat attendu : `OK    Résumer l'inventaire`, puis `Imports de modules : exercice validé`.

Un package regroupe des types (`java.util`) ; un module regroupe des packages et précise ceux qu'il exporte (`java.base`). L'import de module permet d'employer les noms simples des types publics exportés accessibles au code appelant. Il ne copie pas les classes, ne les charge pas toutes et ne remplace pas la déclaration des dépendances d'une application modulaire.

**Algorithme en français** : placer `import module java.base;` après le `package`, recompiler, puis exécuter le test. Si un nom devient ambigu, ajouter un import de type explicite pour trancher.

> [!TIP]
> **Ce qu'il faut retenir**
> - Un import de module rend visibles les types publics de tous les packages exportés par ce module.
> - Il porte sur un module, pas sur un package.
> - Le gain de concision doit être comparé au risque d'ambiguïté des noms.

Source : [JEP 511, Module Import Declarations](https://openjdk.org/jeps/511).

## Corrigé - TP - Imports de modules

[Solution complète dans le dépôt](solutions/imports-de-modules/)

**Emplacement** : `src/training/modules/Inventaire.java`, depuis `exercices/imports-de-modules`. Les fragments ci-dessous remplacent les éléments nommés ; conservez le reste du fichier. Pour relancer la vérification, utilisez les commandes du début du chapitre. Pour tester directement la solution fournie, revenez à la racine, entrez dans `solutions/imports-de-modules`, puis utilisez les mêmes commandes.

Une ligne, à placer après le `package` :

```java
import module java.base;
```

`java.base` exporte notamment `java.util`, `java.io`, `java.nio.file` et `java.time`. Les types publics des packages exportés accessibles au code appelant deviennent utilisables par leur nom simple.

`import module M` est un import à la demande des types publics exportés accessibles, incluant ceux des modules lus transitivement via M. Le confort a une contrepartie : si l'on importe `java.base` et `java.desktop`, le nom simple `List` devient ambigu entre `java.util.List` et `java.awt.List`. Un import explicite `import java.util.List;` tranche. Dans cet exercice, gardez seulement `import module java.base;`.

# TP - Corps de constructeurs flexibles

`Capteur` est une classe abstraite dont le constructeur appelle `etiquette()`, redéfinie par ses sous-classes : il observe donc un objet encore en construction. `CapteurNomme` appelle `super()` en première instruction, avec deux conséquences.

Depuis la racine du dépôt :

```
cd exercices/constructeurs-flexibles
```

**Fichier à modifier** : `src/training/sensors/CapteurNomme.java`.

```
javac -d out src/training/sensors/*.java test/training/sensors/*.java
```

```
java -cp out training.sensors.CapteurNommeTest
```

Au premier lancement :

```text
ÉCHEC La base lit le nom déjà affecté
OK    Refuser un nom vide
ÉCHEC Refuser avant de construire la base
```

Les deux échecs disent la même chose sous deux angles : la base est construite trop tôt. Elle lit `nom` avant son affectation, donc `null`, et un nom invalide n'est refusé qu'une fois la base déjà construite.

Le travail : déplacer la validation et l'affectation **avant** `super()`.

Avant Java 25 sans preview, l'appel explicite à `super()` devait ouvrir le constructeur. Java 25 permet de préparer l'état dans un prologue, avec des restrictions : on peut ici affecter le champ déclaré par `CapteurNomme`, mais pas lire librement l'objet en construction ni appeler ses méthodes d'instance. Cet exemple montre le mécanisme ; appeler une méthode redéfinissable depuis un constructeur reste délicat à concevoir.

**Algorithme en français** : refuser d'abord le nom invalide, affecter ensuite le champ `final`, puis appeler `super()`. Relancer le test pour vérifier la valeur observée par la base et l'absence de construction en cas d'erreur.

**Avant de continuer** : la dernière ligne doit afficher `Constructeurs flexibles : exercice validé`. Le nom est validé et affecté avant que la base appelle `etiquette()`.

> [!NOTE]
> **Question : Peut-on utiliser `this` librement avant `super()` ?**
> Non. Java 25 autorise un prologue limité avant l'appel explicite au constructeur parent ; l'objet ne doit pas s'échapper et certaines utilisations de `this` restent interdites.

> [!TIP]
> **Ce qu'il faut retenir**
> - Le prologue permet de valider et préparer les arguments avant de construire la base.
> - Un champ de l'objet peut être affecté lorsque les règles d'initialisation le permettent.
> - Le but est d'empêcher le constructeur parent d'observer un état invalide.

Source : [JEP 513, Flexible Constructor Bodies](https://openjdk.org/jeps/513).

## Corrigé - TP - Corps de constructeurs flexibles

[Solution complète dans le dépôt](solutions/constructeurs-flexibles/)

**Emplacement** : `src/training/sensors/CapteurNomme.java`, depuis `exercices/constructeurs-flexibles`. Les fragments ci-dessous remplacent les éléments nommés ; conservez le reste du fichier. Pour relancer la vérification, utilisez les commandes du début du chapitre. Pour tester directement la solution fournie, revenez à la racine, entrez dans `solutions/constructeurs-flexibles`, puis utilisez les mêmes commandes.

```java
CapteurNomme(String nom) {
    if (nom == null || nom.isBlank()) {
        throw new IllegalArgumentException("nom obligatoire");
    }
    this.nom = nom;
    super();
}
```

Le champ est `final`, et il est pourtant affecté avant `super()` : c'est permis, et c'est ce qui garantit que la base ne verra jamais sa valeur par défaut.

# TP - Stream Gatherers

## Regrouper sans quitter le Stream

Un Stream décrit un traitement : `map` transforme chaque élément, `filter` décide de le garder. Supposons maintenant qu'on veuille regrouper `1, 2, 3, 4, 5` deux par deux, puis continuer à traiter ces lots. Il faut retenir un premier nombre jusqu'à l'arrivée du suivant. Ce besoin était programmable auparavant ; Java 24 apporte une manière standard d'ajouter cette opération au milieu du pipeline.

**À essayer** : revenez à la racine du dépôt et lancez JShell :

```
jshell
```

Saisissez les imports, puis le pipeline :

```java
import java.util.List;
import java.util.stream.Stream;
import java.util.stream.Gatherers;
Stream.of(1, 2, 3, 4, 5).gather(Gatherers.windowFixed(2)).toList();
```

**À observer** : le résultat est `[[1, 2], [3, 4], [5]]`. Le dernier lot incomplet est conservé. Trois noms désignent trois rôles : `gather(...)` applique l'opération au Stream, un `Gatherer` décrit cette opération et `Gatherers` fournit les fabriques du JDK. On peut donc utiliser un Gatherer sans en écrire un.

Prédisez maintenant ce qui entre dans `map`. Collez cette expression sur une seule ligne dans JShell :

```java
Stream.of(1, 2, 3, 4, 5).gather(Gatherers.windowFixed(2)).map(List::size).toList();
```

Résultat : `[2, 2, 1]`. Après `gather`, les éléments sont des listes ; `map` reçoit chaque lot. `gather` et `map` sont intermédiaires : ils renvoient un Stream. `toList()` termine et déclenche l'évaluation. `collect(...)` est également terminale : elle utilise un `Collector` pour construire le résultat final. Une opération intermédiaire peut retenir plusieurs entrées avant d'émettre.

## Utiliser les opérations fournies

Sur les mêmes nombres, voici ce que produisent les fabriques du JDK lorsqu'on termine par `toList()` :

| Opération dans `gather(...)` | Résultat ou rôle |
|---|---|
| `Gatherers.windowFixed(2)` | `[[1, 2], [3, 4], [5]]`, lots sans recouvrement |
| `Gatherers.windowSliding(2)` | `[[1, 2], [2, 3], [3, 4], [4, 5]]`, fenêtres glissantes |
| `Gatherers.scan(() -> 0, Integer::sum)` | `[1, 3, 6, 10, 15]`, totaux successifs |
| `Gatherers.fold(() -> 0, Integer::sum)` | `[15]`, un total émis dans le Stream |
| `Gatherers.mapConcurrent(2, n -> n * 2)` | `[2, 4, 6, 8, 10]`, fonction appliquée avec concurrence bornée, ordre conservé |

Remplacez l'opération dans le premier pipeline pour vérifier ces prédictions. `fold` reste ici une opération intermédiaire malgré son résultat unique. `mapConcurrent` utilise des threads virtuels, abordés au chapitre Concurrence ; retenez pour l'instant son rôle, différent du regroupement en lots.

Deux opérations peuvent s'enchaîner par deux appels à `gather`, ou s'assembler en une seule avec `andThen`. Collez ces deux lignes dans JShell :

```java
Stream.of(1, 2, 3, 4, 5).gather(Gatherers.scan(() -> 0, Integer::sum)).gather(Gatherers.windowFixed(2)).toList();
Stream.of(1, 2, 3, 4, 5).gather(Gatherers.scan(() -> 0, Integer::sum).andThen(Gatherers.windowFixed(2))).toList();
```

Les deux affichent :

```text
[[1, 3], [6, 10], [15]]
```

`scan` produit les totaux 1, 3, 6, 10, 15, puis `windowFixed(2)` les groupe deux par deux. `andThen` sert à nommer une combinaison pour la réutiliser.

Quittez JShell avec `/exit`. Source : [API Gatherers, Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/stream/Gatherers.html).

## Garder le premier relevé de chaque capteur

`SerieDeReleves` traite une liste de relevés, chacun portant le nom d'un capteur et une valeur. C'est tout le domaine.

Pour `A:20, B:17, A:21, C:19`, on veut `A:20, B:17, C:19`. La clé est le capteur, pas le relevé entier : `distinct()` conserverait les deux relevés de A, car leurs valeurs diffèrent. Il faut mémoriser les clés déjà vues et transmettre seulement leur premier relevé.

| Entrée | Clés vues avant | Décision | Clés vues après |
|---|---|---|---|
| `A:20` | aucune | Transmettre | A |
| `B:17` | A | Transmettre | A, B |
| `A:21` | A, B | Ne rien émettre, continuer | A, B |
| `C:19` | A, B | Transmettre | A, B, C |

Le `Set` ne sert pas à construire la sortie : il répond « déjà vu ? ». Les relevés sont transmis dans l'ordre de lecture, donc l'ensemble n'a pas besoin d'être ordonné.

Depuis la racine du dépôt :

```
cd exercices/stream-gatherers
```

**Fichier à modifier** : `src/training/releves/SerieDeReleves.java`.

```
javac -d out src/training/releves/*.java test/training/releves/*.java
```

```
java -cp out training.releves.SerieDeRelevesTest
```

Au premier lancement :

```text
ÉCHEC Ne garder que le premier relevé de chaque capteur
ÉCHEC Conserver l'ordre de rencontre des capteurs
OK    Découper en fenêtres fixes de deux valeurs
2 vérification(s) en échec
```

Le gatherer `premierPar(cle)` pousse aujourd'hui tout ce qu'il reçoit. Il lui manque un **état privé** : l'ensemble des clés déjà rencontrées.

Dans `premierPar`, `T` désigne le type de l'élément et `K` celui de sa clé ; `cle.apply(element)` extrait ici le capteur. Ajoutez les imports `java.util.Set` et `java.util.HashSet`, puis remplacez le corps de cette méthode. Conservez les méthodes de pipeline et les tests.

Les rôles se rattachent à l'algorithme :

| Rôle | Ce qu'il fait | Dans cet exercice |
|---|---|---|
| Initializer | Crée l'état d'une évaluation | `Etat::new` crée un ensemble vide |
| Integrator | Reçoit état, élément et aval, la suite du pipeline | Ajoute la clé, transmet si elle est nouvelle |
| Finisher | Peut émettre à la fin de l'entrée | Aucun élément retenu à vider ici |
| Combiner | Combine des états partiels pour une stratégie parallèle | Pas de combinaison pour cette version séquentielle |

`Set.add` renvoie `true` si la clé est nouvelle. Dans ce cas, `aval.push(element)` transmet le relevé et renvoie si l'aval accepte encore des éléments ; retourner ce booléen respecte sa demande d'arrêt. Pour un doublon, n'appelez pas `push`, mais retournez `true` pour poursuivre jusqu'au capteur suivant. Un `false` signifierait « arrêter », pas « ignorer ce relevé ».

L'état doit être créé dans l'initializer, pas capturé depuis un ensemble extérieur. Ainsi, réutiliser le même Gatherer pour une seconde évaluation séquentielle repart sans capteur mémorisé. Les fabriques permettent d'omettre les rôles inutiles : ici `ofSequential` reçoit seulement l'initializer et l'integrator.

La ligne verte n'est pas un cadeau, c'est un filet : elle utilise `windowFixed`, fourni par le JDK, et garantit que votre modification ne casse pas le reste du pipeline. Elle montre au passage que la dernière fenêtre incomplète est conservée, et non jetée.

**Question de débriefing** : pourquoi ce gatherer est-il construit avec `ofSequential`, et que faudrait-il fournir de plus pour qu'il supporte un flux parallèle ?

**Algorithme en français** : créer un ensemble de clés pour une évaluation du pipeline ; pour chaque relevé, transmettre le premier portant une clé nouvelle et ignorer les suivants ; continuer jusqu'à la fin du flux.

**Avant de continuer** : la dernière ligne doit afficher `Stream Gatherers validé`. Expliquez pourquoi un doublon ne doit rien émettre mais doit laisser continuer le flux.

> [!TIP]
> **Ce qu'il faut retenir**
> - Un Gatherer étend un pipeline par une opération intermédiaire personnalisée.
> - Son état appartient à une évaluation du pipeline.
> - Ne rien émettre et arrêter le traitement sont deux décisions différentes.
> - Une implémentation parallèle demande une stratégie de combinaison correcte.

Source : [API Gatherer, Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/stream/Gatherer.html).

## Arrêter le flux avant la fin

L'integrator de `premierPar` renvoie `true` pour un doublon : il ignore le relevé mais continue la lecture. Renvoyer `false` arrête la lecture. C'est ce qui permet de traiter un Stream infini.

Relancez JShell :

```
jshell
```

Saisissez l'import, puis le pipeline sur une seule ligne :

```java
import java.util.stream.*;
Stream.iterate(1, n -> n + 1).gather(Gatherer.ofSequential(Gatherer.Integrator.of((Void etat, Integer n, Gatherer.Downstream<? super Integer> aval) -> { aval.push(n); return n < 3; }))).toList();
```

Résultat :

```text
[1, 2, 3]
```

`Stream.iterate` produit 1, 2, 3… sans fin. Le `3` est transmis, puis l'integrator renvoie `false` : `4` n'est jamais lu. Ce Gatherer n'a pas d'état, il n'a donc pas d'initializer. Les types de la lambda (`Void etat, Integer n, …`) sont écrits parce que JShell ne peut pas les déduire ici, sans méthode autour pour les fixer.

> [!NOTE]
> **Question : `takeWhile` ne fait-il pas la même chose ?**
> Presque. `Stream.iterate(1, n -> n + 1).takeWhile(n -> n < 3).toList()` rend `[1, 2]` : `takeWhile` écarte l'élément qui rompt la condition, alors que ce Gatherer le transmet avant de s'arrêter. Le Gatherer peut en plus décider de s'arrêter d'après un état accumulé.

Quittez JShell avec `/exit`. Source : [Gatherer.Integrator, Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/stream/Gatherer.Integrator.html).

## Corrigé - TP - Stream Gatherers

[Solution complète dans le dépôt](solutions/stream-gatherers/)

**Emplacement** : `src/training/releves/SerieDeReleves.java`, depuis `exercices/stream-gatherers`. Les fragments ci-dessous remplacent les éléments nommés ; conservez le reste du fichier. Pour relancer la vérification, utilisez les commandes du début du chapitre. Pour tester directement la solution fournie, revenez à la racine, entrez dans `solutions/stream-gatherers`, puis utilisez les mêmes commandes.

L'état est créé par l'initializer, et il appartient à **une évaluation du pipeline**, jamais au code appelant. C'est ce qui rend le gatherer réutilisable sans partager d'état entre deux appels.

Ajoutez `import java.util.Set;` et `import java.util.HashSet;` aux imports existants. Remplacez uniquement la méthode `premierPar` par le bloc suivant.

```java
static <T, K> Gatherer<T, ?, T> premierPar(Function<? super T, ? extends K> cle) {
    final class Etat {
        private final Set<K> vues = new HashSet<>();
    }

    return Gatherer.ofSequential(
            Etat::new,
            (etat, element, aval) -> {
                if (etat.vues.add(cle.apply(element))) {
                    return aval.push(element);
                }
                return true;
            }
    );
}
```

Le `return true` du cas dupliqué ne veut pas dire « émis », il veut dire « continue » : l'intégrateur rend `false` uniquement pour demander l'arrêt anticipé du flux.

**Réponse au débriefing** : `ofSequential` convient à cette implémentation, qui mémorise les clés et transmet les relevés dans l'ordre de lecture. Une stratégie parallèle demanderait un état et un **combiner** adaptés à la règle du premier relevé ; fusionner simplement les ensembles de clés ne suffit pas à corriger des relevés déjà transmis. Préserver l'ordre n'interdit pas en soi le parallélisme. Voir le [contrat de Gatherer](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/stream/Gatherer.html).

# TP - Threads virtuels

`LotDeTaches` reçoit une liste d'identifiants et exécute une tâche par identifiant. Chaque tâche attend 10 millisecondes, comme le ferait un appel réseau, puis rend son résultat.

Depuis la racine du dépôt :

```
cd exercices/threads-virtuels
```

**Fichier à modifier** : `src/training/taches/LotDeTaches.java`.

```
javac -d out src/training/taches/*.java test/training/taches/*.java
```

```
java -cp out training.taches.LotDeTachesTest
```

Au premier lancement :

```text
Durée mesurée : 3052 ms pour 1000 tâches de 10 ms.
OK    Rendre les 1000 résultats dans l'ordre des identifiants
ÉCHEC Exécuter les 1000 tâches de 10 ms en moins d'une seconde
1 vérification(s) en échec
```

La durée est une mesure : votre chiffre sera différent, autour de trois secondes. C'est l'ordre de grandeur qui compte, pas la valeur.

Le point à remarquer avant d'écrire quoi que ce soit : **le test n'inspecte pas le type des threads**. Aucun compteur ni `isVirtual()` ; il mesure la durée autour de l'appel. Un pool de quatre threads répartit 1000 attentes de 10 ms en quatre files, soit un plancher théorique proche de 2,5 secondes. Un exécuteur créant un thread virtuel par tâche permet à beaucoup de ces attentes de se chevaucher. Leur démarrage n'est pas simultané, et la durée dépend du poste.

Un thread de plateforme mobilise un thread du système d'exploitation. Un thread virtuel est géré par la JVM et s'exécute sur un thread de plateforme appelé **porteur**. Lors d'une attente prise en charge, il peut se détacher ; le porteur exécute alors un autre thread virtuel. Ce mécanisme augmente le nombre d'opérations en attente que le service peut supporter, sans ajouter de capacité CPU.

Un seul geste est demandé, et il ne touche ni à la méthode qui attend, ni au corps des tâches, ni au test.

**Question de débriefing** : la même bascule appliquée à 1000 calculs de 10 millisecondes de CPU, et non d'attente, ne gagnerait rien. Pourquoi ?

**Algorithme en français** : remplacer le pool fixe par un exécuteur créant un thread virtuel par tâche, conserver la collecte des `Future` dans le même ordre, puis comparer la durée mesurée.

**Avant de continuer** : la dernière ligne doit afficher `Threads virtuels validé`. Les résultats gardent l'ordre demandé et la durée passe sous le seuil pédagogique du test.

> [!TIP]
> **Ce qu'il faut retenir**
> - Les threads virtuels augmentent la capacité des traitements qui passent du temps à attendre.
> - Ils ne rendent pas un calcul CPU plus rapide.
> - Le style reste un traitement séquentiel lisible dans chaque thread ; la JVM gère son montage sur les porteurs.

Source : [JEP 444, Virtual Threads](https://openjdk.org/jeps/444).

## Corrigé - TP - Threads virtuels

[Solution complète dans le dépôt](solutions/threads-virtuels/)

**Emplacement** : `src/training/taches/LotDeTaches.java`, depuis `exercices/threads-virtuels`. Les fragments ci-dessous remplacent les éléments nommés ; conservez le reste du fichier. Pour relancer la vérification, utilisez les commandes du début du chapitre. Pour tester directement la solution fournie, revenez à la racine, entrez dans `solutions/threads-virtuels`, puis utilisez les mêmes commandes.

Une ligne :

```java
try (var executeur = Executors.newVirtualThreadPerTaskExecutor()) {
```

à la place de :

```java
try (var executeur = Executors.newFixedThreadPool(4)) {
```

Le test doit désormais rendre tous les résultats et passer sous son seuil d'une seconde. La durée exacte dépend du poste et de sa charge ; ce seuil pédagogique n'est pas un benchmark de production. L'ordre des résultats vient de l'ordre de lecture des `Future`, pas de l'ordre d'exécution.

**Réponse au débriefing** : les mêmes 1000 tâches occupées à **calculer** pendant 10 ms ne gagneraient rien. Un thread virtuel qui calcule ne libère pas son thread porteur, puisqu'il ne se bloque jamais. Le plancher devient le nombre de cœurs disponibles, et créer 1000 threads virtuels ne fait qu'ajouter de l'ordonnancement par-dessus. La bascule ne rend rien plus rapide, elle **cesse d'immobiliser un thread OS pendant une attente**.

# TP - Scoped Values

## Comprendre avant de passer aux tâches concurrentes

Une requête porte l’identifiant `R-42`. Son traitement appelle plusieurs méthodes : `traiter()` → `enregistrer()` → `tracer()`. La dernière doit écrire `R-42:enregistrement`, pour qu’on retrouve les traces de cette requête.

On peut passer l’identifiant en paramètre à chaque méthode : c’est une bonne solution quand le trajet reste simple. Avec de nombreux intermédiaires, cela leur impose parfois de recevoir et retransmettre une donnée qu’ils n’utilisent pas. Cette information qui accompagne l’opération s’appelle ici le **contexte**.

Dans une application de commandes, les étapes vérifient le stock, calculent le prix et enregistrent la commande. Chaque message doit reprendre le bon identifiant. Un champ partagé contenant directement `R-42` pourrait être écrasé par une autre requête. Le besoin est que chaque traitement retrouve son information, puis cesse de l'exposer quand il se termine.

## Solution 1 : ThreadLocal, enregistrer puis retirer

`ThreadLocal` offre un emplacement propre à chaque thread. Si le thread A y écrit `R-42` et le thread B `R-99`, chacun retrouve sa valeur avec `get()`, même en utilisant la même clé. Cette isolation ne transmet pas une valeur vers un autre thread et ne sécurise pas automatiquement un objet mutable partagé.

**À essayer** : depuis la racine du dépôt, créez `essais-guide/DemoThreadLocal.java` avec ce fichier complet :

```java
public class DemoThreadLocal {
    private static final ThreadLocal<String> REQUETE = new ThreadLocal<>();

    public static void main(String[] args) {
        REQUETE.set("R-42");
        try {
            traiter();
            System.out.println(REQUETE.get()); // le traitement a fini
        } finally {
            REQUETE.remove();
        }
        System.out.println(REQUETE.get());
    }

    static void traiter() { enregistrer(); }
    static void enregistrer() { tracer(); }
    static void tracer() {
        System.out.println(REQUETE.get() + ":enregistrement");
    }
}
```

```
java essais-guide/DemoThreadLocal.java
```

**À observer** : la sortie est `R-42:enregistrement`, puis `R-42`, puis `null`. Le retour de `traiter()` n'efface pas la valeur. Si le thread est réutilisé pour une autre demande sans remplacement ni retrait, l'ancien identifiant peut être relu. Pour ce contexte temporaire, `remove()` dans un `finally` organise le nettoyage même si le traitement échoue. Ici, `get()` après retrait rend la valeur initiale `null` du `ThreadLocal` créé sans initializer.

Source : [API ThreadLocal, Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/ThreadLocal.html).

## Solution 2 : Scoped Values, limiter la liaison à l'appel

`ScopedValue` permet d’associer ce contexte à l’exécution d’un appel. Les méthodes appelées qui ont accès à la clé peuvent alors lire la donnée, sans paramètre supplémentaire. Ce premier exemple utilise un seul thread : les threads virtuels ne sont pas nécessaires.

```java
public class DemoScopedValues {
    private static final ScopedValue<String> REQUETE = ScopedValue.newInstance();

    public static void main(String[] args) {
        System.out.println(REQUETE.isBound());
        ScopedValue.where(REQUETE, "R-42").run(() -> traiter());
        System.out.println(REQUETE.isBound());
    }

    static void traiter() { enregistrer(); }
    static void enregistrer() { tracer(); }
    static void tracer() {
        System.out.println(REQUETE.get() + ":enregistrement");
    }
}
```

Enregistrez ce fichier complet dans `essais-guide/DemoScopedValues.java`, puis exécutez depuis la racine du dépôt avec Java 25 :

```
java essais-guide/DemoScopedValues.java
```

Prédire la sortie avant de lancer :

```text
false
R-42:enregistrement
false
```

`REQUETE` est la clé d’accès ; `R-42` est la donnée. Leur association s’appelle une **liaison**. `where(...).run(...)` exécute `traiter()` avec cette liaison dans le thread courant. Elle reste disponible pendant ses appels à `enregistrer()` puis `tracer()` : c’est la **portée** de la liaison. `run()` ne crée aucun thread.

Après le retour de `run()`, `isBound()` vaut `false` dans cet exemple. Appeler `get()` à cet endroit lèverait `NoSuchElementException`. La liaison se termine aussi si une exception remonte : aucun `remove()` à placer dans un `finally`. Si une liaison extérieure existait, elle serait restaurée.

> [!NOTE]
> **Pourquoi une clé `static` ne mélange-t-elle pas les requêtes ?**
> Les threads peuvent partager la même clé tout en ayant des liaisons différentes. Deux threads qui lient respectivement `R-42` et `R-99` lisent chacun leur identifiant. Un champ partagé contenant directement l’identifiant n’offrirait pas cette séparation.

> [!WARNING]
> **L’objet transporté n’est pas rendu immuable**
> Une `String` est immuable ; une liste mutable reste modifiable même si elle est transportée par `ScopedValue`. Préférer un contexte immuable pour cet usage. Il n’y a pas de `set()` pour remplacer la liaison en place, mais un appel imbriqué peut établir une autre liaison temporaire, puis retrouver la précédente à son retour.

## Comparer le même besoin

| Question | ThreadLocal | Scoped Values |
|---|---|---|
| Lire l'identifiant sans paramètre intermédiaire ? | Oui, dans le thread courant | Oui, dans la portée active |
| Rendre la valeur disponible ? | `set(valeur)` | `where(CLE, valeur).run(...)` ou `call(...)` |
| Retrouver la valeur ? | `get()` | `get()` |
| Au retour du traitement ? | La valeur peut rester attachée au thread | La liaison de l'appel se termine, la précédente est restaurée |
| Responsabilité pour ce contexte temporaire ? | Organiser le retrait dans `finally` | Délimiter l'appel qui a besoin du contexte |

**Avant de continuer** : avec quelle solution faut-il programmer le retrait ? Avec `ThreadLocal`. La fin d'une liaison Scoped Values termine une association, elle ne détruit pas l'objet transporté.

**À essayer** : dans `DemoScopedValues.java`, remplacez temporairement `traiter()` par `static void traiter() { throw new IllegalStateException("essai"); }`. Entourez seulement l'appel à `run()` d'un `try/catch (IllegalStateException e)` qui affiche `e.getMessage()`, en conservant le dernier `isBound()` après le `catch`. La sortie attendue est `false`, `essai`, `false` : le retour exceptionnel termine aussi la liaison. Remettez ensuite le fichier initial.

Les paramètres explicites restent adaptés aux dépendances simples. `ScopedValue` est utile pour un contexte lu à travers plusieurs appels, dont la disponibilité doit se terminer avec l’opération. Un `ThreadLocal` permet aussi une lecture sans paramètre, mais demande d’organiser explicitement la durée de présence de la valeur, avec `set()` et `remove()`.

Source : [API ScopedValue, Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/ScopedValue.html).

## Appliquer le concept à l’exercice

`TraitementTrace` reçoit un contexte de requête, réduit à un identifiant, et lance une tâche par étape. Chaque étape doit préfixer sa trace par l'identifiant de la requête, sans le recevoir en paramètre.

Le changement par rapport au premier exemple est le passage à d’autres threads. Une tâche soumise à un exécuteur ne reçoit pas automatiquement la liaison du thread appelant. La lambda transporte l’objet `contexte`, puis la tâche établit sa propre liaison avec `ScopedValue.where(CONTEXTE, contexte).call(() -> tracerUne(etape))`. `call()` renvoie le résultat, là où `run()` ne renvoie rien.

Depuis la racine du dépôt :

```
cd exercices/scoped-values
```

**Fichier à modifier** : `src/training/contexte/TraitementTrace.java`.

```
javac -d out src/training/contexte/*.java test/training/contexte/*.java
```

```
java -cp out training.contexte.TraitementTraceTest
```

Au premier lancement :

```text
ÉCHEC Lire l'identifiant de la requête dans chaque tâche
OK    Ne laisser aucune liaison après le traitement
1 vérification(s) en échec
```

Chaque tâche rend `absent:...`. La raison mérite d'être comprise avant de coder.

> [!NOTE]
> **Pourquoi le code de départ échoue**
> Une valeur posée dans un `ThreadLocal` appartient au thread qui l'a posée, ici le thread appelant. Les tâches s'exécutent sur d'autres threads, qui ne la voient pas.
>
> **Ce n'est pas propre aux threads virtuels.** Un pool fixe de threads de plateforme produit le même échec avec ce `ThreadLocal` : le contexte est absent parce que le thread est différent, pas parce qu'il est virtuel.
>
> `ScopedValue` ne se propage pas davantage tout seul vers les tâches d'un exécuteur : la liaison est explicite, tâche par tâche. C'est justement ce que l'exercice fait écrire.

La ligne verte est un filet : le code de départ retire son `ThreadLocal` dans un `finally`, et la vérification garantit que la nouvelle version ne laisse pas fuir davantage.

Ce test observe l'absence de contexte dans le thread appelant après un traitement réussi ; il ne teste pas toutes les sorties exceptionnelles ni les tâches filles. L'exemple précédent et le contrat de l'API expliquent la fin de liaison en cas d'exception.

Dans `TraitementTrace.java`, modifiez le champ `CONTEXTE`, l'établissement de la liaison dans la lambda soumise, `contexteLie()` et `tracerUne()`. Retirez `CONTEXTE.set(...)` et le `finally` de nettoyage, en conservant la fermeture de l'exécuteur et les `catch`. La lambda capture la donnée `contexte` ; le `where` exécuté **dans la tâche** crée sa liaison. `call()` renvoie la trace, contrairement à `run()` qui ne renvoie pas de résultat.

**Question de débriefing** : qu'est-ce qu'un `ScopedValue` interdit, qu'un `ThreadLocal` autorisait ?

**Algorithme en français** : remplacer la clé mutable par une `ScopedValue`, capturer le contexte dans la lambda de chaque tâche, établir la liaison dans cette tâche autour de l'appel qui doit la lire, puis supprimer le nettoyage manuel devenu inutile.

**Avant de continuer** : la dernière ligne doit afficher `Scoped Values validé`. Chaque trace retrouve son identifiant, et le thread appelant ne conserve pas de contexte après l'appel.

> [!TIP]
> **Ce qu'il faut retenir**
> - Une liaison rend une valeur accessible aux appels descendants pendant un bloc borné.
> - La clé ne fournit pas de `set()` ; une portée imbriquée peut toutefois établir une liaison temporaire différente.
> - L'objet transporté n'est pas rendu immuable par l'API.
> - Une tâche d'exécuteur ordinaire doit établir explicitement sa liaison.

Source : [JEP 506, Scoped Values](https://openjdk.org/jeps/506).

## Corrigé - TP - Scoped Values

[Solution complète dans le dépôt](solutions/scoped-values/)

**Emplacement** : `src/training/contexte/TraitementTrace.java`, depuis `exercices/scoped-values`. Les fragments ci-dessous remplacent les éléments nommés ; conservez le reste du fichier. Pour relancer la vérification, utilisez les commandes du début du chapitre. Pour tester directement la solution fournie, revenez à la racine, entrez dans `solutions/scoped-values`, puis utilisez les mêmes commandes.

Le champ change de nature, et la liaison devient explicite autour de chaque tâche :

```java
private static final ScopedValue<ContexteRequete> CONTEXTE = ScopedValue.newInstance();

encours.add(executeur.submit(() ->
        ScopedValue.where(CONTEXTE, contexte).call(() -> tracerUne(etape))));
```

Le `finally` qui appelait `CONTEXTE.remove()` disparaît : il n'y a plus rien à nettoyer, la liaison meurt avec le bloc `call()`, y compris si celui-ci lève.

La sonde de fuite change de méthode :

```java
boolean contexteLie() {
    return CONTEXTE.isBound();
}
```

Et `tracerUne` n'a plus de cas d'absence à traiter, puisqu'un `get()` hors liaison lève au lieu de rendre `null` :

```java
private String tracerUne(String etape) {
    ContexteRequete contexte = CONTEXTE.get();
    return contexte.identifiant() + ":" + etape;
}
```

**Réponse au débriefing** : le code ayant accès au `ThreadLocal` pouvait remplacer sa valeur par `set()`, et devait prévoir son retrait par `remove()`. `ScopedValue` ne propose pas de `set()` : il établit une liaison pour la durée de `call()` ou `run()`, puis restaure automatiquement l’état précédent. Une portée imbriquée peut établir une autre liaison temporaire ; l’objet transporté, lui, n’est pas rendu immuable. Le test d’absence de liaison reste utile pour vérifier le contrat du traitement.
