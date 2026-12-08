import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;
class Atelier {
    static void producteurs(List<Source> sources, ExecutorService executor, BlockingQueue<Evenement> file) {
        for (var source : sources) executor.submit(() -> {
            while (!Thread.currentThread().isInterrupted()) file.add(source.suivant());
        });
    }
    static void actualiser(SequencedMap<String,Alerte> tableau, Alerte alerte) {
        tableau.putLast(alerte.chambre(),alerte);
        System.out.println("--- Tableau de bord ---");
        tableau.reversed().values().forEach(System.out::println);
    }
    public static void main(String[] args) {
        String etape = args.length==0 ? "0" : args[0];
        var sources = Capteurs.sources(args.length>1 ? Integer.parseInt(args[1]) : 3);
        var mono = Stream.generate(sources.getFirst()::suivant);
        switch(etape) {
            case "0" -> mono.limit(10).forEach(System.out::println);
            case "1" -> mono.limit(10).map(Regles::decrire).forEach(System.out::println);
            case "2" -> Regles.fenetres(mono.limit(15)).forEach(System.out::println);
            case "tours" -> Regles.fenetres(Capteurs.parTours(sources).limit(12)).forEach(System.out::println);
            case "3","4","5" -> {
                var file = new LinkedBlockingQueue<Evenement>();
                try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
                    try {
                        producteurs(sources,executor,file);
                        var flux = Capteurs.flux(file).limit(14L*sources.size());
                        if (etape.equals("3")) flux.map(Regles::decrire).forEach(System.out::println);
                        else {
                            var alertes = flux.gather(Regles.episodes());
                            if (etape.equals("4")) alertes.forEach(System.out::println);
                            else {
                                var tableau = new LinkedHashMap<String,Alerte>();
                                alertes.forEach(a -> actualiser(tableau,a));
                            }
                        }
                    } finally { executor.shutdownNow(); }
                }
            }
            default -> throw new IllegalArgumentException("Étapes : 0, 1, 2, tours, 3, 4, 5");
        }
    }
}
