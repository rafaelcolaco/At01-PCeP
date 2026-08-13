public class Main {

    private static final int QTD_MINIMA = 5;
    private static final int QTD_MAXIMA = 15;
    private static final long PAUSA_MS = 80;

    public static void main(String[] args) {
        SorteadorQuantidades sorteador = new SorteadorQuantidades(QTD_MINIMA, QTD_MAXIMA);

        int quantidadePares = sorteador.sortear();
        int quantidadeImpares = sorteador.sortearDiferenteDe(quantidadePares);

        System.out.println("=== Geracao alternada de numeros pares e impares ===");
        System.out.printf("Sorteio -> PARES: %d numeros | IMPARES: %d numeros%n%n",
                quantidadePares, quantidadeImpares);

        Alternador alternador = new Alternador(Turno.PAR);

        GeradorNumeros pares = new GeradorPares(alternador, quantidadePares, PAUSA_MS);
        GeradorNumeros impares = new GeradorImpares(alternador, quantidadeImpares, PAUSA_MS);

        pares.start();
        impares.start();

        try {
            pares.join();
            impares.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Execucao interrompida antes do termino das Threads.");
            return;
        }

        System.out.printf("%nFim da execucao. Total de numeros gerados: %d.%n",
                quantidadePares + quantidadeImpares);
    }
}
