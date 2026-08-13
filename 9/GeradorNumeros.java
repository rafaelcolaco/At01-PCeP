//Classe base das threads geradoras.
public abstract class GeradorNumeros extends Thread {

    private final Alternador alternador;
    private final Turno turno;
    private final int quantidade;
    private final long pausaMs;

    protected GeradorNumeros(String nome, Alternador alternador, Turno turno,
                             int quantidade, long pausaMs) {
        super(nome);
        if (alternador == null || turno == null) {
            throw new IllegalArgumentException("Alternador e turno sao obrigatorios.");
        }
        if (quantidade < 1) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
        this.alternador = alternador;
        this.turno = turno;
        this.quantidade = quantidade;
        this.pausaMs = pausaMs;
    }

    protected abstract int calcularNumero(int indice);

    @Override
    public void run() {
        try {
            for (int i = 0; i < quantidade; i++) {
                alternador.aguardarVez(turno);
                try {
                    System.out.printf("%-9s | numero %-4d | %d de %d%n",
                            getName(), calcularNumero(i), i + 1, quantidade);
                    if (pausaMs > 0) {
                        Thread.sleep(pausaMs);
                    }
                } finally {
                    alternador.passarVez(turno);
                }
            }
            System.out.printf(">> %s terminou (gerou %d numeros).%n", getName(), quantidade);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.printf(">> %s foi interrompida.%n", getName());
        } finally {
            alternador.encerrar(turno);
        }
    }

    public int getQuantidade() {
        return quantidade;
    }

    public Turno getTurno() {
        return turno;
    }
}
