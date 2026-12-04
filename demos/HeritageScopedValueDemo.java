import java.util.concurrent.Executors;
import java.util.concurrent.StructuredTaskScope;

public class HeritageScopedValueDemo {
    static final ScopedValue<String> REQUETE = ScopedValue.newInstance();

    static String lire() {
        return REQUETE.isBound() ? REQUETE.get() : "absent";
    }

    public static void main(String[] args) throws Exception {
        ScopedValue.where(REQUETE, "R-42").call(() -> {
            try (var scope = StructuredTaskScope.open()) {
                var lu = scope.fork(HeritageScopedValueDemo::lire);
                scope.join();
                System.out.println("fork : " + lu.get());
            }
            try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
                var lu = executor.submit(HeritageScopedValueDemo::lire);
                System.out.println("executor : " + lu.get());
            }
            return null;
        });
    }
}
