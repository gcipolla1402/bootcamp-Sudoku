import java.util.Scanner;

public class Sudoku {

    private static final int TAMANHO = 9;
    private static int[][] tabuleiro = {
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9}
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            exibirTabuleiro();

            System.out.println("Digite a linha (0-8), a coluna (0-8) e o número (1-9), ou -1 para sair:");
            int linha = scanner.nextInt();
            if (linha == -1) break;

            int coluna = scanner.nextInt();
            int numero = scanner.nextInt();

            if (podeColocar(linha, coluna, numero)) {
                tabuleiro[linha][coluna] = numero;
            } else {
                System.out.println("Movimento inválido!");
            }

            if (estaCompleto()) {
                System.out.println("Parabéns, você completou o Sudoku!");
                break;
            }
        }

        scanner.close();
    }

    private static void exibirTabuleiro() {
        for (int i = 0; i < TAMANHO; i++) {
            if (i % 3 == 0 && i != 0) {
                System.out.println("------+-------+------");
            }
            for (int j = 0; j < TAMANHO; j++) {
                if (j % 3 == 0 && j != 0) {
                    System.out.print("| ");
                }
                System.out.print(tabuleiro[i][j] == 0 ? ". " : tabuleiro[i][j] + " ");
            }
            System.out.println();
        }
    }

    private static boolean podeColocar(int linha, int coluna, int numero) {
        if (tabuleiro[linha][coluna] != 0) return false;

        for (int i = 0; i < TAMANHO; i++) {
            if (tabuleiro[linha][i] == numero || tabuleiro[i][coluna] == numero) {
                return false;
            }
        }

        int inicioLinha = (linha / 3) * 3;
        int inicioColuna = (coluna / 3) * 3;
        for (int i = inicioLinha; i < inicioLinha + 3; i++) {
            for (int j = inicioColuna; j < inicioColuna + 3; j++) {
                if (tabuleiro[i][j] == numero) {
                    return false;
                }
            }
        }

        return true;
    }

    private static boolean estaCompleto() {
        for (int i = 0; i < TAMANHO; i++) {
            for (int j = 0; j < TAMANHO; j++) {
                if (tabuleiro[i][j] == 0) return false;
            }
        }
        return true;
    }
}