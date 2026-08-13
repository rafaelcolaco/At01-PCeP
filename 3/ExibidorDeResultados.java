import java.util.List;

// apresentacao dos dados no console.
public class ExibidorDeResultados {

    private static final int NUMEROS_POR_LINHA = 10;

    public void exibir(String titulo, List<Integer> numeros) {
        System.out.println();
        System.out.println("=== " + titulo + " ===");

        if (numeros.isEmpty()) {
            System.out.println("Nenhum numero foi gerado.");
            return;
        }

        for (int i = 0; i < numeros.size(); i++) {
            System.out.printf("%6d", numeros.get(i));
            if ((i + 1) % NUMEROS_POR_LINHA == 0) {
                System.out.println();
            }
        }
        if (numeros.size() % NUMEROS_POR_LINHA != 0) {
            System.out.println();
        }

        exibirResumo(numeros);
    }

    private void exibirResumo(List<Integer> numeros) {
        int menor = numeros.get(0);
        int maior = numeros.get(0);
        long soma = 0;

        for (int n : numeros) {
            if (n < menor) {
                menor = n;
            }
            if (n > maior) {
                maior = n;
            }
            soma += n;
        }

        System.out.println("---------------------------------");
        System.out.println("Total gerado : " + numeros.size());
        System.out.println("Menor valor  : " + menor);
        System.out.println("Maior valor  : " + maior);
        System.out.printf("Media        : %.2f%n", (double) soma / numeros.size());
    }
}
