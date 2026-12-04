#!/usr/bin/env bash
set -euo pipefail

REPO_DIR="$(cd "$(dirname "$0")/.." && pwd)"
BUILD_DIR="$(mktemp -d "${TMPDIR:-/tmp}/java-21-25-labs.XXXXXX")"
trap 'rm -rf "$BUILD_DIR"' EXIT

compile_and_run() {
  local module_dir="$1"
  local main_class="$2"
  local output_dir="$BUILD_DIR/$(basename "$module_dir")"

  mkdir -p "$output_dir"
  find "$module_dir/src" "$module_dir/test" -name '*.java' -print0 \
    | xargs -0 javac --release 25 -d "$output_dir"
  java -cp "$output_dir" "$main_class"
}

compile_starter() {
  local module_dir="$1"
  local main_class="$2"
  local expected_message="$3"
  local output_dir="$BUILD_DIR/starter-$(basename "$module_dir")"
  local test_output

  mkdir -p "$output_dir"
  find "$module_dir/src" "$module_dir/test" -name '*.java' -print0 \
    | xargs -0 javac --release 25 -d "$output_dir"

  if test_output="$(java -cp "$output_dir" "$main_class" 2>&1)"; then
    echo "Le code de départ $(basename "$module_dir") ne contient plus l'échec pédagogique attendu." >&2
    return 1
  fi

  if [[ "$test_output" != *"$expected_message"* ]]; then
    echo "Échec inattendu dans $(basename "$module_dir"):" >&2
    echo "$test_output" >&2
    return 1
  fi

  echo "Code de départ $(basename "$module_dir") compilable, échec pédagogique confirmé."
}

# Exercices par sujet du chapitre « Langage et collections »

compile_starter "$REPO_DIR/exercices/pattern-matching-switch" \
  "training.shapes.ShapeDescriberTest" \
  "Décrire un triangle"
compile_starter "$REPO_DIR/exercices/record-patterns" \
  "training.geometry.SegmentDescriberTest" \
  "Reconnaître un segment réduit à un point"
compile_starter "$REPO_DIR/exercices/collections-sequencees" \
  "training.sequenced.WaitingLineTest" \
  "Placer un ticket prioritaire en tête de file"
compile_starter "$REPO_DIR/exercices/constructeurs-flexibles" \
  "training.sensors.CapteurNommeTest" \
  "La base lit le nom déjà affecté"

compile_and_run "$REPO_DIR/solutions/pattern-matching-switch" "training.shapes.ShapeDescriberTest"
compile_and_run "$REPO_DIR/solutions/record-patterns" "training.geometry.SegmentDescriberTest"
compile_and_run "$REPO_DIR/solutions/collections-sequencees" "training.sequenced.WaitingLineTest"
compile_and_run "$REPO_DIR/solutions/constructeurs-flexibles" "training.sensors.CapteurNommeTest"

# Exercices par sujet des chapitres « Pipelines de données » et « Concurrence »

compile_starter "$REPO_DIR/exercices/stream-gatherers" \
  "training.releves.SerieDeRelevesTest" \
  "Ne garder que le premier relevé de chaque capteur"
compile_starter "$REPO_DIR/exercices/threads-virtuels" \
  "training.taches.LotDeTachesTest" \
  "Exécuter les 1000 tâches de 10 ms en moins d'une seconde"
compile_starter "$REPO_DIR/exercices/scoped-values" \
  "training.contexte.TraitementTraceTest" \
  "Lire l'identifiant de la requête dans chaque tâche"

compile_and_run "$REPO_DIR/solutions/stream-gatherers" "training.releves.SerieDeRelevesTest"
compile_and_run "$REPO_DIR/solutions/threads-virtuels" "training.taches.LotDeTachesTest"
compile_and_run "$REPO_DIR/solutions/scoped-values" "training.contexte.TraitementTraceTest"

# TP complémentaires

compile_starter "$REPO_DIR/exercices/switch-type-ouvert" \
  "training.tableau.AfficheurTest" \
  "Signaler un texte vide ou fait d'espaces"
compile_starter "$REPO_DIR/exercices/table-sequencee" \
  "training.historique.HistoriqueTest" \
  "Trouver la page visitée il y a le plus longtemps"
compile_starter "$REPO_DIR/exercices/variables-anonymes" \
  "training.config.ConfigurationTest" \
  "Donner la clé d'un paramètre"
compile_starter "$REPO_DIR/exercices/programmation-orientee-donnees" \
  "training.journal.JournalTest" \
  "Décrire une connexion"
compile_starter "$REPO_DIR/exercices/gatherers-finisher" \
  "training.cours.CoursTest" \
  "Cumuler les volumes jour après jour"
compile_starter "$REPO_DIR/exercices/verrou-et-attente" \
  "training.guichet.GuichetTest" \
  "Traiter les 100 demandes en moins d'une seconde"
compile_starter "$REPO_DIR/exercices/synthese" \
  "training.mediatheque.MediathequeTest" \
  "Étape 1 : retenir un livre d'un genre suivi"

compile_and_run "$REPO_DIR/solutions/switch-type-ouvert" "training.tableau.AfficheurTest"
compile_and_run "$REPO_DIR/solutions/table-sequencee" "training.historique.HistoriqueTest"
compile_and_run "$REPO_DIR/solutions/variables-anonymes" "training.config.ConfigurationTest"
compile_and_run "$REPO_DIR/solutions/programmation-orientee-donnees" "training.journal.JournalTest"
compile_and_run "$REPO_DIR/solutions/gatherers-finisher" "training.cours.CoursTest"
compile_and_run "$REPO_DIR/solutions/verrou-et-attente" "training.guichet.GuichetTest"

# La solution de la synthèse utilise la concurrence structurée, en preview dans Java 25.
SYNTHESE_OUTPUT="$BUILD_DIR/synthese"
mkdir -p "$SYNTHESE_OUTPUT"
find "$REPO_DIR/solutions/synthese/src" "$REPO_DIR/solutions/synthese/test" -name '*.java' -print0 \
  | xargs -0 javac --release 25 --enable-preview -d "$SYNTHESE_OUTPUT"
java --enable-preview -cp "$SYNTHESE_OUTPUT" training.mediatheque.MediathequeTest

# Trois exercices dont le juge n'est pas un test

starter_ne_compile_pas() {
  local module_dir="$1"
  local output_dir="$BUILD_DIR/nocompile-$(basename "$module_dir")"
  mkdir -p "$output_dir"

  if find "$module_dir/src" "$module_dir/test" -name '*.java' -print0 \
      | xargs -0 javac --release 25 -d "$output_dir" 2>/dev/null; then
    echo "Le code de départ $(basename "$module_dir") compile alors qu'il ne devrait pas." >&2
    return 1
  fi
  echo "Code de départ $(basename "$module_dir") non compilable, comme attendu."
}

starter_ne_compile_pas "$REPO_DIR/exercices/imports-de-modules"
compile_and_run "$REPO_DIR/solutions/imports-de-modules" "training.modules.InventaireTest"

if java "$REPO_DIR/exercices/fichiers-source-compacts/Bienvenue.java" >/dev/null 2>&1; then
  echo "Le fichier de départ fichiers-source-compacts s'exécute alors qu'il est vide de code." >&2
  exit 1
fi
echo "Code de départ fichiers-source-compacts non exécutable, comme attendu."
java "$REPO_DIR/solutions/fichiers-source-compacts/Bienvenue.java"

JAVADOC_MD="$BUILD_DIR/javadoc-markdown"
javadoc -quiet -d "$JAVADOC_MD" \
  "$REPO_DIR/solutions/javadoc-markdown/src/training/docs/Temperature.java" >/dev/null 2>&1
grep -q "<li>Celsius</li>" "$JAVADOC_MD/training/docs/Temperature.html"
echo "Javadoc Markdown de la solution rendue en HTML, comme attendu."

DEMO_OUTPUT="$BUILD_DIR/demos"
mkdir -p "$DEMO_OUTPUT"
find "$REPO_DIR/demos" -name '*.java' -print0 \
  | xargs -0 javac --release 25 --enable-preview -Xlint:-preview -d "$DEMO_OUTPUT"

java -cp "$DEMO_OUTPUT" CompactHello
java -cp "$DEMO_OUTPUT" UnnamedVariablesDemo
java -cp "$DEMO_OUTPUT" GatherersDemo
java -cp "$DEMO_OUTPUT" ModuleImportDemo
java -cp "$DEMO_OUTPUT" FlexibleConstructorDemo
java -cp "$DEMO_OUTPUT" KemDemo
java -cp "$DEMO_OUTPUT" KdfDemo
java --enable-native-access=ALL-UNNAMED -cp "$DEMO_OUTPUT" FfmStrlenDemo
java -cp "$DEMO_OUTPUT" ClassFileDemo
java -cp "$DEMO_OUTPUT" SansScopeDemo
java --enable-preview -cp "$DEMO_OUTPUT" HeritageScopedValueDemo

JAVADOC_OUTPUT="$BUILD_DIR/javadoc"
javadoc -quiet -d "$JAVADOC_OUTPUT" "$REPO_DIR/demos/MarkdownDocsDemo.java"
test -f "$JAVADOC_OUTPUT/MarkdownDocsDemo.html"

echo "Toutes les solutions et démonstrations Java ont été validées."
