package estruturarepetitiva;

/**
 * O for é ótimo para repetições baseadas em CONTAGEM
 * (progressiva ou regressiva).
 *
 *   i++  -> i = i + 1
 *   i--  -> i = i - 1
 */
public class Ex05ForContagem {

    public static void main(String[] args) {

        System.out.println("=== Contagem progressiva ===");
        for (int i = 0; i < 5; i++) {
            System.out.println("Valor de i: " + i);
        }

        System.out.println();
        System.out.println("=== Contagem regressiva ===");
        for (int i = 4; i >= 0; i--) {
            System.out.println("Valor de i: " + i);
        }

        System.out.println();
        System.out.println("=== De 2 em 2 (números pares de 0 a 10) ===");
        for (int i = 0; i <= 10; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.println();
        System.out.println("=== Tabuada do 7 ===");
        int n = 7;
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%d x %d = %d%n", n, i, n * i);
        }

        // Atenção ao escopo: a variável i declarada no for
        // só existe DENTRO do for.
        // System.out.println(i);  // ERRO: i não existe aqui
    }
}
