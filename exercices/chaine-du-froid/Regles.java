import java.util.*;
import java.util.stream.*;
class Regles {
    static String decrire(Evenement e) {
        throw new UnsupportedOperationException("À compléter : decrire");
    }
    static Stream<Alerte> fenetres(Stream<Evenement> flux) {
        throw new UnsupportedOperationException("À compléter : fenetres");
    }
    static Gatherer<Evenement,?,Alerte> episodes() {
        return Gatherer.ofSequential(HashMap<String,List<Releve>>::new, (series,e,sortie) -> {
            throw new UnsupportedOperationException("Traiter un événement");
        });
    }
}
