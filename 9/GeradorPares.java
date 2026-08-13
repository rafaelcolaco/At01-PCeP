//Gera a sequencia de numeros pares.
public class GeradorPares extends GeradorNumeros {

    public GeradorPares(Alternador alternador, int quantidade, long pausaMs) {
        super("PARES", alternador, Turno.PAR, quantidade, pausaMs);
    }

    @Override
    protected int calcularNumero(int indice) {
        return indice * 2;
    }
}
