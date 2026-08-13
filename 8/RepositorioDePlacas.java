import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

//Armazena as placas geradas.
public class RepositorioDePlacas {

    private final Set<Placa> placas = Collections.synchronizedSet(new LinkedHashSet<Placa>());

    public boolean adicionar(Placa placa) {
        return placas.add(placa);
    }

    public int quantidade() {
        return placas.size();
    }

    public List<Placa> listar() {
        synchronized (placas) {
            return new ArrayList<Placa>(placas);
        }
    }
}
