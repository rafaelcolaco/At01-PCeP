import java.util.EnumSet;
import java.util.Set;

//Controla a vez de cada thread.
public class Alternador {

    private final Set<Turno> ativos = EnumSet.allOf(Turno.class);

    private Turno vez;

    public Alternador(Turno primeiro) {
        if (primeiro == null) {
            throw new IllegalArgumentException("O turno inicial nao pode ser nulo.");
        }
        this.vez = primeiro;
    }

    public synchronized void aguardarVez(Turno turno) throws InterruptedException {
        while (vez != turno) {
            wait();
        }
    }

    public synchronized void passarVez(Turno turno) {
        Turno outro = turno.oposto();
        if (ativos.contains(outro)) {
            vez = outro;
        }
        notifyAll();
    }

    public synchronized void encerrar(Turno turno) {
        ativos.remove(turno);
        Turno outro = turno.oposto();
        if (ativos.contains(outro)) {
            vez = outro;
        }
        notifyAll();
    }

    public synchronized Turno getVez() {
        return vez;
    }
}
