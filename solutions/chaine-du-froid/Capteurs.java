import java.time.LocalTime;
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

sealed interface Evenement permits Releve, PorteOuverte, PorteFermee, Degivrage {}
record Releve(String chambre, double celsius, LocalTime heure) implements Evenement {}
record PorteOuverte(String chambre, LocalTime heure) implements Evenement {}
record PorteFermee(String chambre, LocalTime heure) implements Evenement {}
record Degivrage(String chambre, LocalTime heure) implements Evenement {}
record Alerte(String chambre, List<Releve> releves) {
    public String toString() {
        var temperatures = releves.stream().map(r -> Double.toString(r.celsius())).collect(Collectors.joining(", "));
        return "ALERTE " + chambre + " : " + temperatures + " °C depuis " + releves.getFirst().heure();
    }
}
class Source {
    private static final String[] SERIES = {
        "6.5 O 8.4 9.1 9.6 9.8 F 7.2 8.6 8.9 9.3 6.8",
        "4 9 D 4.2 4.1 8.7 4.3 4 4.4 4.2 4.1 4",
        "8.2 8.5 8.8 5.1 5 4.9 5.3 5.2 5 4.8 5.1 5"
    };
    final String chambre;
    final int latence;
    final String[] scenario;
    final Random hasard;
    int index;
    Source(int numero, boolean lente) {
        chambre = "CF-" + numero;
        latence = lente ? 2000 : 1000;
        hasard = new Random(numero);
        scenario = SERIES[Math.min(numero, 3)-1].split(" ");
    }
    Evenement suivant() {
        try { Thread.sleep(latence); }
        catch (InterruptedException e) { throw new CancellationException(); }
        var heure = LocalTime.of(10,0).plusMinutes(index);
        var valeur = index < scenario.length ? scenario[index] : String.valueOf(hasard.nextInt(31,71)/10.0);
        index++;
        return switch (valeur) {
            case "O" -> new PorteOuverte(chambre, heure);
            case "F" -> new PorteFermee(chambre, heure);
            case "D" -> new Degivrage(chambre, heure);
            default -> new Releve(chambre, Double.parseDouble(valeur), heure);
        };
    }
}
class Capteurs {
    static List<Source> sources(int n) {
        return IntStream.rangeClosed(1,n).mapToObj(i -> new Source(i, n > 3 || i == 3)).toList();
    }
    static Stream<Evenement> parTours(List<Source> sources) {
        return Stream.iterate(0,i -> (i+1)%sources.size()).map(i -> sources.get(i).suivant());
    }
    static Stream<Evenement> flux(BlockingQueue<Evenement> file) {
        return Stream.generate(() -> {
            try { return file.take(); }
            catch (InterruptedException e) { throw new CancellationException(); }
        });
    }
}
