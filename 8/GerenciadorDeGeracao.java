import java.util.ArrayList;
import java.util.List;

//Coordena a geracao das placas usando varias threads.
public class GerenciadorDeGeracao {

    private RepositorioDePlacas repositorio = new RepositorioDePlacas();
    private final List<GeradorThread> threads = new ArrayList<GeradorThread>();
    private long tempoDecorridoMs = 0;

    public RepositorioDePlacas executar(int quantidade, int numeroThreads) {
        validar(quantidade, numeroThreads);
        repositorio = new RepositorioDePlacas();
        threads.clear();
        tempoDecorridoMs = 0;
        criarThreads(quantidade, numeroThreads);

        long inicio = System.currentTimeMillis();

        for (GeradorThread t : threads) {
            t.start();
        }

        for (GeradorThread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Execucao interrompida: " + e.getMessage());
            }
        }

        tempoDecorridoMs = System.currentTimeMillis() - inicio;
        return repositorio;
    }

    private void validar(int quantidade, int numeroThreads) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade X deve ser maior que zero.");
        }
        if (numeroThreads <= 0) {
            throw new IllegalArgumentException("O numero de threads deve ser maior que zero.");
        }
        if (quantidade > GeradorDePlacas.totalDeCombinacoes()) {
            throw new IllegalArgumentException("Nao existem combinacoes suficientes no padrao Mercosul.");
        }
    }

    private void criarThreads(int quantidade, int numeroThreads) {
        int usadas = Math.min(numeroThreads, quantidade);
        int base = quantidade / usadas;
        int resto = quantidade % usadas;

        for (int i = 0; i < usadas; i++) {
            int cota = base + (i < resto ? 1 : 0);
            threads.add(new GeradorThread("Thread-" + (i + 1), cota, repositorio));
        }
    }

    public long getTempoDecorridoMs() {
        return tempoDecorridoMs;
    }

    public List<GeradorThread> getThreads() {
        return new ArrayList<GeradorThread>(threads);
    }
}
