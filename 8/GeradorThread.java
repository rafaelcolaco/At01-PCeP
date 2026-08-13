//Responsavel por executar a geracao de placas em uma thread.
public class GeradorThread extends Thread {

    private final int cota;
    private final RepositorioDePlacas repositorio;
    private final GeradorDePlacas gerador;

    private int tentativas = 0;
    private int repetidas = 0;

    public GeradorThread(String nome, int cota, RepositorioDePlacas repositorio) {
        super(nome);
        this.cota = cota;
        this.repositorio = repositorio;
        this.gerador = new GeradorDePlacas();
    }

    @Override
    public void run() {
        int geradas = 0;
        while (geradas < cota) {
            Placa placa = gerador.gerar();
            tentativas++;
            if (repositorio.adicionar(placa)) {
                geradas++;
            } else {
                repetidas++;
            }
        }
        System.out.printf("  [%s] gerou %d placas (%d sorteios, %d repetidas descartadas)%n",
                getName(), geradas, tentativas, repetidas);
    }

    public int getCota() {
        return cota;
    }

    public int getTentativas() {
        return tentativas;
    }

    public int getRepetidas() {
        return repetidas;
    }
}
