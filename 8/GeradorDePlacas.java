import java.util.Random;

//Gera placas no padrao Mercosul brasileiro.
public class GeradorDePlacas {

    private static final String LETRAS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String NUMEROS = "0123456789";

    private final Random random;

    public GeradorDePlacas() {
        this(new Random());
    }

    public GeradorDePlacas(Random random) {
        this.random = random;
    }

    public Placa gerar() {
        StringBuilder sb = new StringBuilder(7);
        sb.append(sortearLetra());
        sb.append(sortearLetra());
        sb.append(sortearLetra());
        sb.append(sortearNumero());
        sb.append(sortearLetra());
        sb.append(sortearNumero());
        sb.append(sortearNumero());
        return new Placa(sb.toString());
    }

    private char sortearLetra() {
        return LETRAS.charAt(random.nextInt(LETRAS.length()));
    }

    private char sortearNumero() {
        return NUMEROS.charAt(random.nextInt(NUMEROS.length()));
    }

    public static long totalDeCombinacoes() {
        return 26L * 26 * 26 * 26 * 10 * 10 * 10;
    }
}
