package estruturarepetitiva;

import java.util.Scanner;

/**
 * Estrutura repetitiva "para" (for).
 *
 *   for (início ; condição ; incremento) {
 *       comandos
 *   }
 *
 *   início     -> executa somente na primeira vez
 *   condição   -> V: executa e volta | F: pula fora
 *   incremento -> executa toda vez depois de voltar
 *
 * Quando usar: quando se SABE previamente a quantidade de repetições.
 *
 * Problema: ler um inteiro N e depois N números inteiros;
 * ao final mostrar a soma dos N números.
 *
 * Exemplo de entrada para testar:  3  5 2 4   -> saída: 11
 */
public class Ex04For {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos números? ");
        int n = sc.nextInt();

        int soma = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Número #" + (i + 1) + ": ");
            int x = sc.nextInt();
            soma += x;
        }

        System.out.println("Soma = " + soma);
        sc.close();
    }
}
