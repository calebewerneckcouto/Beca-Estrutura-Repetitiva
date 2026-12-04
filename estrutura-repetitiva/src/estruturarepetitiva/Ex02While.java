package estruturarepetitiva;

import java.util.Scanner;

/**
 * Estrutura repetitiva "enquanto" (while).
 *
 *   while (condição) {
 *       comandos
 *   }
 *
 * Regra:  V -> executa e volta  |  F -> pula fora
 * Quando usar: quando NÃO se sabe previamente quantas repetições serão feitas.
 *
 * Problema: ler números inteiros até que um zero seja lido
 * e mostrar a soma dos números lidos.
 *
 * Exemplo de entrada para testar:  5 2 4 0   -> saída: 11
 */
public class Ex02While {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite números inteiros (0 para terminar):");
        int x = sc.nextInt();
        int soma = 0;

        while (x != 0) {
            soma = soma + x;     // ou: soma += x;
            x = sc.nextInt();    // lê o próximo número ANTES de testar de novo
        }

        System.out.println("Soma = " + soma);
        sc.close();
    }
}
