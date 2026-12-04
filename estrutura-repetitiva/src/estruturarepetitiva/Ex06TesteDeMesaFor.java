package estruturarepetitiva;

/**
 * Exercícios de teste de mesa com for.
 *
 * Tente descobrir a saída de cada bloco no papel ANTES de executar.
 * Depois rode o programa e confira (a resposta está no comentário "Saída").
 */
public class Ex06TesteDeMesaFor {

    public static void main(String[] args) {

        // ---------- Teste 1 ----------
        // Saída: 4 64 64 74 9   (tudo na mesma linha, sem espaço entre as voltas)
        //        voltas: "4 6" "4 6" "4 7" "4 9"
        System.out.println("--- Teste 1 ---");
        {
            int x = 4;
            int y = x + 2;
            for (int i = 0; i < x; i++) {
                System.out.print(x + " " + y);
                y = y + i;
            }
            System.out.println();
        }

        // ---------- Teste 2 ----------
        // Saída: 1234
        System.out.println("--- Teste 2 ---");
        {
            int x, y;
            for (int i = 1; i < 5; i++) {
                y = i - 1;
                x = i * 10;
                System.out.print(i);
            }
            System.out.println();
        }

        // ---------- Teste 3 ----------
        // Saída:
        //   010
        //   111
        //   213
        //   316
        System.out.println("--- Teste 3 ---");
        {
            int y = 10;
            for (int i = 0; i < 4; i++) {
                System.out.print(i);
                y = y + i;
                System.out.println(y);
            }
        }

        // ---------- Teste 4 ----------
        // Saída:
        //   04
        //   14
        //   24
        //   34
        System.out.println("--- Teste 4 ---");
        {
            int x = 4;
            int y = 0;
            for (int i = 0; i < x; i++) {
                System.out.print(i);
                System.out.println(x);
                y = y + 10;
            }
        }

        // ---------- Teste 5 ----------
        // Saída: 6   (0 + 1 + 2 + 3)
        System.out.println("--- Teste 5 ---");
        {
            int x = 4;
            int y = 0;
            for (int i = 0; i < x; i++) {
                y = y + i;
            }
            System.out.println(y);
        }

        // ---------- Teste 6 ----------
        // Repare: a condição do for NÃO usa o i, e sim y < x.
        // Saída:
        //   0
        //   1
        System.out.println("--- Teste 6 ---");
        {
            int x = 8;
            int y = 3;
            for (int i = 0; y < x; i++) {
                x = x - 2;
                y = y + 1;
                System.out.println(i);
            }
        }
    }
}
