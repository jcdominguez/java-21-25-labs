import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class SansScopeDemo {
    static final long DEBUT = System.nanoTime();

    static long ms() {
        return (System.nanoTime() - DEBUT) / 1_000_000;
    }

    static String client() throws InterruptedException {
        Thread.sleep(30);
        return "client";
    }

    static String commandes() throws InterruptedException {
        Thread.sleep(50);
        throw new IllegalStateException("commandes indisponibles");
    }

    static String droits() throws InterruptedException {
        Thread.sleep(2000);
        System.out.println(ms() + " ms : droits terminé");
        return "droits";
    }

    static String avecTry() throws Exception {
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            Future<String> client = executor.submit(SansScopeDemo::client);
            Future<String> commandes = executor.submit(SansScopeDemo::commandes);
            Future<String> droits = executor.submit(SansScopeDemo::droits);
            return client.get() + commandes.get() + droits.get();
        }
    }

    static String sansTry() throws Exception {
        var executor = Executors.newVirtualThreadPerTaskExecutor();
        Future<String> client = executor.submit(SansScopeDemo::client);
        Future<String> commandes = executor.submit(SansScopeDemo::commandes);
        Future<String> droits = executor.submit(SansScopeDemo::droits);
        return client.get() + commandes.get() + droits.get();
    }

    public static void main(String[] args) throws Exception {
        boolean sansTry = args.length > 0 && args[0].equals("sans-try");
        try {
            System.out.println(sansTry ? sansTry() : avecTry());
        } catch (ExecutionException e) {
            System.out.println(ms() + " ms : l'appelant reçoit « " + e.getCause().getMessage() + " »");
        }
        if (sansTry) {
            Thread.sleep(2500);
        }
    }
}
