package estruturarepetitiva;

import java.util.Locale;
import java.util.Scanner;

/**
 * Estrutura repetitiva "faça-enquanto" (do-while).
 *
 *   do {
 *       comandos
 *   } while (condição);
 *
 * Regra:  V -> volta  |  F -> pula fora
 * O bloco executa PELO MENOS UMA VEZ, pois a condição é verificada no final.
 *
 * Problema: ler uma temperatura em Celsius, mostrar em Fahrenheit
 * e perguntar se o usuário deseja repetir (s/n).
 *
 *   F = 9C / 5 + 32
 *
 * Exemplo de entrada para testar:
 *   30.0  s  21.0  s  -10.5  n
 */
public class Ex07DoWhile {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        char resp;
        do {
            System.out.print("Digite a temperatura em Celsius: ");
            double c = sc.nextDouble();
            double f = 9.0 * c / 5.0 + 32.0;
            System.out.printf("Equivalente em Fahrenheit: %.1f%n", f);
            System.out.print("Deseja repetir (s/n)? ");
            resp = sc.next().charAt(0);
        } while (resp != 'n');

        System.out.println("Programa encerrado.");
        sc.close();
    }
}
