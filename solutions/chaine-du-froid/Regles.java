import java.util.*;
import java.util.stream.*;
class Regles {
    static String decrire(Evenement e) {
        return switch(e) {
            case Releve(var c,var t,var h) when t > 8 -> h+" "+c+" relevé "+t+" °C CHAUD";
            case Releve(var c,var t,var h) -> h+" "+c+" relevé "+t+" °C";
            case PorteOuverte(var c,var h) -> h+" "+c+" porte ouverte";
            case PorteFermee(var c,var h) -> h+" "+c+" porte fermée";
            case Degivrage(var c,var h) -> h+" "+c+" dégivrage";
        };
    }
    static Stream<Alerte> fenetres(Stream<Evenement> flux) {
        return flux.filter(Releve.class::isInstance).map(Releve.class::cast)
            .gather(Gatherers.windowSliding(3))
            .filter(f -> f.size()==3 && f.stream().allMatch(r -> r.celsius()>8))
            .map(f -> new Alerte(f.getFirst().chambre(), f));
    }
    static Gatherer<Evenement,?,Alerte> episodes() {
        return Gatherer.ofSequential(HashMap<String,List<Releve>>::new, (series,e,sortie) -> {
            return switch(e) {
                case Releve r when r.celsius()>8 -> {
                    var serie = series.computeIfAbsent(r.chambre(), k -> new ArrayList<>());
                    if (serie.size()==3) yield true;
                    serie.add(r);
                    yield serie.size()!=3 || sortie.push(new Alerte(r.chambre(),List.copyOf(serie)));
                }
                case Releve r -> { series.remove(r.chambre()); yield true; }
                case PorteOuverte _, PorteFermee _, Degivrage _ -> true;
            };
        });
    }
}
