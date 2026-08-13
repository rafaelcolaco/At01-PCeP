//Gera a sequencia de numeros impares.
public class GeradorImpares extends GeradorNumeros {

    public GeradorImpares(Alternador alternador, int quantidade, long pausaMs) {
        super("IMPARES", alternador, Turno.IMPAR, quantidade, pausaMs);
    }

    @Override
    protected int calcularNumero(int indice) {
        return indice * 2 + 1;
    }
}
