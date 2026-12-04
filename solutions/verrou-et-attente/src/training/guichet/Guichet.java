package training.guichet;

import java.util.concurrent.Executors;

/// Un guichet traite des demandes. Chacune attend 50 ms la réponse d'un
/// service externe, puis s'ajoute au compteur des demandes traitées.
final class Guichet {
    private int traitees = 0;

    void traiterTout(int demandes) {
        try (var executeur = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < demandes; i++) {
                executeur.submit(this::traiter);
            }
        }
    }

    /// L'attente se fait hors du verrou : les demandes attendent ensemble.
    private void traiter() {
        attendreLeServiceExterne();
        compter();
    }

    /// Le verrou ne protège plus que ce qu'il doit protéger : le compteur.
    private synchronized void compter() {
        traitees++;
    }

    synchronized int traitees() {
        return traitees;
    }

    private static void attendreLeServiceExterne() {
        try {
            Thread.sleep(50);
        } catch (InterruptedException interruption) {
            Thread.currentThread().interrupt();
        }
    }
}
