package estruturarepetitiva;

import java.util.Locale;
import java.util.Scanner;

/**
 * Debug (execução passo a passo) no IntelliJ IDEA.
 *
 * No PDF o exemplo é no Eclipse. No IntelliJ os comandos equivalentes são:
 *   - Marcar breakpoint .......... clique na margem ao lado do número da linha (bolinha vermelha)
 *                                  ou Ctrl + F8
 *   - Iniciar o debug ............ ícone do besouro ao lado do main, ou Shift + F9
 *   - Executar uma linha ......... F8 (Step Over)
 *   - Entrar em um método ........ F7 (Step Into)
 *   - Continuar até o próximo
 *     breakpoint ................. F9 (Resume)
 *   - Interromper o debug ........ Ctrl + F2 (quadrado vermelho)
 *
 * Durante o debug, o painel "Variables" mostra o valor de cada variável.
 *
 * Exemplo de entrada para testar: 3.0 4.0 50.0
 */
public class Ex01DebugPassoAPasso {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Largura, comprimento e preço do metro quadrado: ");
        double largura = sc.nextDouble();       // <- coloque o breakpoint aqui
        double comprimento = sc.nextDouble();
        double metroQuadrado = sc.nextDouble();

        double area = largura * comprimento;
        double preco = area * metroQuadrado;

        System.out.printf("AREA = %.2f%n", area);
        System.out.printf("PRECO = %.2f%n", preco);

        sc.close();
    }
}
