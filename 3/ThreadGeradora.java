import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//Responsavel por executar a geracao em uma linha de execucao separada.
public class ThreadGeradora extends Thread {

    private final GeradorDeNumeros gerador;
    private List<Integer> resultado = new ArrayList<>();

    public ThreadGeradora(String nome, GeradorDeNumeros gerador) {
        super(nome); 
        this.gerador = gerador;
    }

    @Override
    public void run() {
        System.out.printf("[%s] iniciou a geracao de %d numeros entre %d e %d...%n",
                getName(), gerador.getQuantidade(), gerador.getMinimo(), gerador.getMaximo());

        this.resultado = gerador.gerar();

        System.out.printf("[%s] finalizou a geracao.%n", getName());
    }

    public List<Integer> getResultado() {
        return Collections.unmodifiableList(resultado);
    }
}
