# Ateliers Java 21 à 25

Ce dépôt accompagne la formation « Nouveautés Java 21 à 25 ». Il contient les exercices, leurs solutions et les démonstrations exécutables avec un JDK 25, sans framework ni dépendance externe.

## Commencer ici

Le [Guide stagiaire](https://jcdominguez.github.io/java-21-25-labs/GUIDE.html) constitue le parcours principal. Il suit les TP dans l'ordre de la formation, donne les consignes détaillées, et place le corrigé de chaque TP à la fin de son chapitre.

Cloner le dépôt :

```bash
git clone https://github.com/jcdominguez/java-21-25-labs.git
```

Entrer dans le dossier :

```bash
cd java-21-25-labs
```

Ouvrir ensuite [le Guide](https://jcdominguez.github.io/java-21-25-labs/GUIDE.html) et commencer par sa section « Avant de commencer ».

## Prérequis

- JDK 25 disponible dans le terminal ;
- Git ;
- un éditeur ou un IDE capable d'ouvrir des sources Java.

Vérifier le runtime :

```bash
java -version
```

Vérifier le compilateur :

```bash
javac -version
```

Les deux commandes doivent annoncer une version 25.

## Organisation du dépôt

```text
GUIDE.html  parcours autonome, énoncés et corrigés
exercices/  code de départ, organisé par sujet
solutions/  résultats de référence
demos/      exemples courts exécutables
scripts/    validation complète du dépôt
```

Chaque exercice est indépendant. Il n'existe ni application globale, ni base de données, ni service réseau à démarrer. Ouvrir le dossier du sujet évite que l'IDE mélange le code de départ et la solution.

## Exercices

| Dossier | Sujet | Vérification |
|---|---|---|
| `pattern-matching-switch` | Pattern matching pour `switch` | Test de comportement |
| `record-patterns` | Record patterns | Test de comportement et relecture |
| `collections-sequencees` | Collections séquencées | Test de comportement |
| `javadoc-markdown` | Commentaires Markdown en Javadoc | Page HTML produite |
| `fichiers-source-compacts` | Fichiers source compacts | Exécution du fichier |
| `imports-de-modules` | Imports de modules | Compilateur puis test |
| `constructeurs-flexibles` | Corps de constructeurs flexibles | Test de comportement |
| `stream-gatherers` | Stream Gatherers | Test de comportement |
| `threads-virtuels` | Threads virtuels | Résultat et durée mesurée |
| `scoped-values` | Scoped Values | Test de comportement |
| `switch-type-ouvert` | `switch` sur un type non scellé, `case null` | Test de comportement et relecture |
| `table-sequencee` | `SequencedMap` | Compilateur puis test |
| `variables-anonymes` | Variables et patterns anonymes | Relecture puis test |
| `programmation-orientee-donnees` | Types scellés, record patterns, constructeur compact | Test puis compilateur |
| `gatherers-finisher` | Gatherers du JDK, finisher | Test de comportement |
| `verrou-et-attente` | Verrou tenu pendant une attente | Résultat et durée mesurée |
| `synthese` | Synthèse, dont la concurrence structurée (preview) | Test de comportement et relecture |

Le Guide donne, pour chaque dossier, la commande exacte, le résultat initial attendu, l'algorithme en français et le corrigé.

## Démonstrations

Le dossier `demos/` complète les exercices avec des exemples sur :

- les variables anonymes ;
- la Javadoc Markdown ;
- les fichiers source compacts ;
- les imports de modules ;
- les constructeurs flexibles ;
- les Stream Gatherers ;
- la Foreign Function & Memory API ;
- la Class-File API ;
- KEM et KDF ;
- la concurrence structurée : trois `Future` sans scope, et l'héritage d'une Scoped Value par une tâche lancée avec `fork` (preview, lancement avec `--enable-preview`).

Les commandes et les résultats attendus sont indiqués dans le Guide.

## Travailler sans perdre ses modifications

Mettre le travail en cours de côté :

```bash
git stash
```

Le récupérer :

```bash
git stash pop
```

Repartir de la version du dépôt :

```bash
git restore .
```

> **Attention**
> `git restore .` supprime les modifications non enregistrées sans demander confirmation. Utiliser `git stash` pour les conserver.

## Solutions

Les solutions sont disponibles dans `solutions/` sous le même nom que les exercices. Pendant la formation, ne les ouvrir qu'au moment indiqué par le formateur.

## Validation complète

Depuis la racine du dépôt :

```bash
./scripts/verify-all.sh
```

Le script vérifie les échecs pédagogiques attendus dans le code de départ, puis compile et exécute les solutions et les démonstrations.
