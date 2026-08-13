import java.util.List;
import java.util.Scanner;

public class Main {

    private static final int PLACAS_POR_LINHA = 8;

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        try {
            System.out.println("=== Gerador de Placas - Padrao Mercosul (LLLNLNN) ===");
            System.out.print("Informe a quantidade X de placas: ");
            int quantidade = lerInteiro(entrada);

            System.out.print("Informe o numero de threads: ");
            int numeroThreads = lerInteiro(entrada);

            GerenciadorDeGeracao gerenciador = new GerenciadorDeGeracao();
            RepositorioDePlacas repositorio = gerenciador.executar(quantidade, numeroThreads);

            exibirPlacas(repositorio.listar());
            exibirResumo(repositorio, gerenciador);
        } catch (IllegalArgumentException e) {
            System.err.println("Erro: " + e.getMessage());
        } finally {
            entrada.close();
        }
    }

    private static int lerInteiro(Scanner entrada) {
        while (true) {
            if (!entrada.hasNext()) {
                throw new IllegalArgumentException("Entrada encerrada antes de informar um numero inteiro.");
            }
            if (entrada.hasNextInt()) {
                return entrada.nextInt();
            }

            entrada.next();
            System.out.print("Valor invalido. Digite um numero inteiro: ");
        }
    }

    private static void exibirPlacas(List<Placa> placas) {
        System.out.println("\n--- Placas geradas ---");
        for (int i = 0; i < placas.size(); i++) {
            System.out.printf("%-9s", placas.get(i).getCodigoFormatado());
            if ((i + 1) % PLACAS_POR_LINHA == 0) {
                System.out.println();
            }
        }
        if (placas.size() % PLACAS_POR_LINHA != 0) {
            System.out.println();
        }
    }

    private static void exibirResumo(RepositorioDePlacas repositorio, GerenciadorDeGeracao gerenciador) {
        int tentativas = 0;
        for (GeradorThread t : gerenciador.getThreads()) {
            tentativas += t.getTentativas();
        }
        System.out.println("\n--- Resumo ---");
        System.out.println("Placas distintas geradas : " + repositorio.quantidade());
        System.out.println("Threads utilizadas       : " + gerenciador.getThreads().size());
        System.out.println("Total de sorteios        : " + tentativas);
        System.out.println("Tempo de execucao        : " + gerenciador.getTempoDecorridoMs() + " ms");
    }
}
