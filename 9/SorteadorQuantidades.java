import java.util.Random;

//Sorteia quantidades diferentes para cada thread.
public class SorteadorQuantidades {

    private final int minimo;
    private final int maximo;
    private final Random random;

    public SorteadorQuantidades(int minimo, int maximo) {
        if (minimo < 1) {
            throw new IllegalArgumentException("O minimo deve ser maior que zero.");
        }
        if (maximo <= minimo) {
            throw new IllegalArgumentException("O maximo deve ser maior que o minimo.");
        }
        this.minimo = minimo;
        this.maximo = maximo;
        this.random = new Random();
    }

    public int sortear() {
        return random.nextInt(maximo - minimo + 1) + minimo;
    }

    public int sortearDiferenteDe(int valor) {
        int novo;
        do {
            novo = sortear();
        } while (novo == valor);
        return novo;
    }
}
