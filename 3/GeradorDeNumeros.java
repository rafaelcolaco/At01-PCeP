import java.util.ArrayList;
import java.util.List;
import java.util.Random;

//Gera X numeros inteiros no intervalo fechado [A, B].
public class GeradorDeNumeros {

    private final int quantidade; // X
    private final int minimo;     // A
    private final int maximo;     // B
    private final Random random;

    public GeradorDeNumeros(int quantidade, int minimo, int maximo) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade (X) deve ser maior que zero.");
        }
        if (minimo > maximo) {
            throw new IllegalArgumentException("O valor minimo (A) nao pode ser maior que o maximo (B).");
        }
        this.quantidade = quantidade;
        this.minimo = minimo;
        this.maximo = maximo;
        this.random = new Random();
    }

    public List<Integer> gerar() {
        List<Integer> numeros = new ArrayList<>(quantidade);
        int amplitude = maximo - minimo + 1;
        for (int i = 0; i < quantidade; i++) {
            numeros.add(minimo + random.nextInt(amplitude));
        }
        return numeros;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public int getMinimo() {
        return minimo;
    }

    public int getMaximo() {
        return maximo;
    }
}
