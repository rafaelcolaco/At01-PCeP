import java.util.List;
 
public class Main {

    public static void main(String[] args) {
        int x = 25;   
        int a = 1;    
        int b = 100;  

        try {
            GeradorDeNumeros gerador = new GeradorDeNumeros(x, a, b);
            ThreadGeradora thread = new ThreadGeradora("Gerador-1", gerador);

            thread.start(); 

            System.out.println("[main] aguardando a thread terminar...");
            thread.join(); 

            List<Integer> numeros = thread.getResultado();
            new ExibidorDeResultados().exibir("Numeros gerados", numeros);

        } catch (IllegalArgumentException e) {
            System.err.println("Erro de parametro: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("A execucao da thread foi interrompida.");
        }
    }
}
