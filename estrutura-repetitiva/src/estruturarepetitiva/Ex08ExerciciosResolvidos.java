package estruturarepetitiva;

import java.util.Locale;
import java.util.Scanner;

/**
 * Exercícios resolvidos de estruturas repetitivas.
 *
 * Exemplo de entrada para testar:
 *   1234 9999 2002
 *   5
 *   4  7.5 9.0 4.0 6.5
 *   -3 15 8
 */
public class Ex08ExerciciosResolvidos {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        // 1) WHILE: senha – repetir até digitar a senha correta (2002)
        System.out.print("Digite a senha: ");
        int senha = sc.nextInt();
        while (senha != 2002) {
            System.out.println("Senha Invalida");
            System.out.print("Digite a senha: ");
            senha = sc.nextInt();
        }
        System.out.println("Acesso Permitido");
        System.out.println();

        // 2) FOR: fatorial de N  (N! = N x (N-1) x ... x 1)
        System.out.print("N para o fatorial: ");
        int n = sc.nextInt();
        long fatorial = 1;
        for (int i = 1; i <= n; i++) {
            fatorial *= i;
        }
        System.out.println(n + "! = " + fatorial);
        System.out.println();

        // 3) FOR: média e maior nota de uma turma
        System.out.print("Quantidade de alunos e as notas: ");
        int qtd = sc.nextInt();
        double soma = 0.0;
        double maior = 0.0;
        for (int i = 0; i < qtd; i++) {
            double nota = sc.nextDouble();
            soma += nota;
            if (i == 0 || nota > maior) {   // if dentro do for
                maior = nota;
            }
        }
        System.out.printf("Média da turma = %.2f%n", soma / qtd);
        System.out.printf("Maior nota = %.1f%n", maior);
        System.out.println();

        // 4) DO-WHILE: validar entrada – repete enquanto o valor estiver fora de 1 a 10
        int valor;
        do {
            System.out.print("Digite um valor de 1 a 10: ");
            valor = sc.nextInt();
            if (valor < 1 || valor > 10) {
                System.out.println("Valor inválido, tente de novo.");
            }
        } while (valor < 1 || valor > 10);
        System.out.println("Valor aceito: " + valor);

        sc.close();
    }
}
