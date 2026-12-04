# Estruturas Repetitivas em Java

Exemplos do capítulo **Estruturas repetitivas** do curso *Java Completo* (Prof. Dr. Nelio Alves – educandoweb.com.br).

Cada classe tem seu próprio método `main` e pode ser executada separadamente.

## Conteúdo

| Arquivo | Tema |
|---|---|
| `Ex01DebugPassoAPasso` | Como usar o debug (execução passo a passo) no IntelliJ |
| `Ex02While` | `while`: somar números até que um zero seja lido |
| `Ex03TesteDeMesaWhile` | Testes de mesa com `while` (com gabarito nos comentários) |
| `Ex04For` | `for`: ler N números e mostrar a soma |
| `Ex05ForContagem` | Contagem progressiva, regressiva, de 2 em 2 e tabuada |
| `Ex06TesteDeMesaFor` | Testes de mesa com `for` (com gabarito nos comentários) |
| `Ex07DoWhile` | `do-while`: conversão Celsius → Fahrenheit com "Deseja repetir (s/n)?" |
| `Ex08ExerciciosResolvidos` | Senha, fatorial, média da turma e validação de entrada |

## Resumo da teoria

| Estrutura | Quando usar | Regra |
|---|---|---|
| `while` | Quando **não** se sabe quantas repetições serão feitas | V: executa e volta · F: pula fora |
| `for` | Quando **se sabe** a quantidade de repetições (contagens) | V: executa e volta · F: pula fora |
| `do-while` | Quando o bloco precisa executar **pelo menos uma vez** | V: volta · F: pula fora |

**while:**

```java
while (condicao) {
    // repete enquanto a condição for verdadeira
}
```

**for:**

```java
for (int i = 0; i < 5; i++) {   // início ; condição ; incremento
    System.out.println("Valor de i: " + i);
}
```

- **início**: executa somente na primeira vez
- **condição**: testada antes de cada volta
- **incremento**: executa toda vez depois de voltar

**do-while:**

```java
do {
    // executa pelo menos uma vez
} while (condicao);
```

## Debug no IntelliJ

| Ação | Atalho |
|---|---|
| Marcar/desmarcar breakpoint | Clique na margem da linha ou `Ctrl + F8` |
| Iniciar o debug | Ícone do besouro ao lado do `main` ou `Shift + F9` |
| Executar uma linha | `F8` (Step Over) |
| Entrar em um método | `F7` (Step Into) |
| Ir até o próximo breakpoint | `F9` (Resume) |
| Parar o debug | `Ctrl + F2` |

## Como executar

1. Abra a pasta do projeto no IntelliJ IDEA (**File → Open**).
2. Se pedir, configure o JDK (versão 17 ou mais recente).
3. Abra uma classe em `src/estruturarepetitiva` e clique no ▶ ao lado do `main`.
4. Nos programas que leem dados do teclado, digite no painel **Run**. O comentário no topo de cada classe traz um exemplo de entrada.
