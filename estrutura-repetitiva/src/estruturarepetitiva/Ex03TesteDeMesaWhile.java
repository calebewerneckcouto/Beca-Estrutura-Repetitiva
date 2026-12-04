package estruturarepetitiva;

/**
 * Exercícios de teste de mesa com while.
 *
 * Tente descobrir a saída de cada bloco no papel ANTES de executar.
 * Depois rode o programa e confira (a resposta está no comentário "Saída").
 * Dica: use o debug (F8) para acompanhar os valores de x e y a cada volta.
 */
public class Ex03TesteDeMesaWhile {

    public static void main(String[] args) {

        // ---------- Teste 1 ----------
        // Saída: 543
        System.out.println("--- Teste 1 ---");
        {
            int x = 5;
            int y = 0;
            while (x > 2) {
                System.out.print(x);
                y = y + x;
                x = x - 1;
            }
            System.out.println();
        }

        // ---------- Teste 2 ----------
        // Saída: 2, 4, 8, 16, 32 (um por linha)
        System.out.println("--- Teste 2 ---");
        {
            int x = 2;
            int y = 0;
            while (x < 60) {
                System.out.println(x);
                x = x * 2;
                y = y + 10;
            }
        }

        // ---------- Teste 3 ----------
        // Saída: nada! Como x == y desde o início, a condição já é falsa
        // e o bloco não executa nenhuma vez.
        System.out.println("--- Teste 3 ---");
        {
            double x = 100;
            double y = 100;
            while (x != y) {
                System.out.print("olha");
                x = Math.sqrt(y);
            }
            System.out.println("(não imprimiu nada)");
        }

        // ---------- Teste 4 ----------
        // Saída: 036912Fim
        System.out.println("--- Teste 4 ---");
        {
            int x = 0;
            int y;
            while (x < 5) {
                y = x * 3;
                System.out.print(y);
                x = x + 1;
            }
            System.out.println("Fim");
        }

        // ---------- Teste 5 ----------
        // Saída:
        //   Olá
        //   2-10
        //   4-11
        //   8-12
        System.out.println("--- Teste 5 ---");
        {
            int x = 2;
            int y = 10;
            System.out.println("Olá");
            while (x < y) {
                System.out.println(x + "-" + y);
                x = x * 2;
                y = y + 1;
            }
        }

        // ---------- Teste 6 ----------
        // Saída:
        //   11
        //   23
        //   36
        //   410
        System.out.println("--- Teste 6 ---");
        {
            int x = 4;
            int y = 0;
            int i = 0;
            while (i < x) {
                i = i + 1;
                y = y + i;
                System.out.print(i);
                System.out.println(y);
            }
        }
    }
}
