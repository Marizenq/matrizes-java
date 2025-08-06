/******************************************************************************

06/07 - ATIVIDADE 1 - MATRIZ

*******************************************************************************/
import java.util.*;  // Importa classes utilitárias como Scanner e ArrayList

public class Matrizes {  // Classe principal do programa

    // Função que soma dois números
    public static int soma(int a, int b) {  
        return a + b;  // Retorna a soma
    }

    // Função que multiplica dois números
    public static int multiplicacao(int a, int b) {  
        return a * b;  // Retorna o produto
    }

    // Função que multiplica duas matrizes e mostra passo a passo
    public static int[][] multiplicarMatrizes(int[][] A, int[][] B) {
        int n = A.length;              // Tamanho da matriz (NxN)
        int[][] C = new int[n][n];     // Matriz resultante inicializada

        System.out.println("\nPasso a passo da multiplicação:");

        for (int i = 0; i < n; i++) {           // Percorre linhas de A
            for (int j = 0; j < n; j++) {       // Percorre colunas de B
                int somaElementos = 0;          // Inicializa soma para C[i][j]
                System.out.print("C[" + i + "][" + j + "] = ");
                for (int k = 0; k < n; k++) {   // Multiplica e soma elementos correspondentes
                    int mult = multiplicacao(A[i][k], B[k][j]); // Produto de elementos
                    somaElementos = soma(somaElementos, mult); // Soma acumulada
                    System.out.print("(" + A[i][k] + "x" + B[k][j] + ")");
                    if (k < n - 1) System.out.print(" + ");  // Formata o passo a passo
                }
                C[i][j] = somaElementos;  // Armazena o resultado na matriz
                System.out.println(" = " + C[i][j]);
            }
        }
        return C;  // Retorna a matriz resultante
    }

    // Função para imprimir uma matriz no console
    public static void imprimirMatriz(int[][] matriz, String nome) {
        System.out.println("\n" + nome + ":");
        for (int[] linha : matriz) {          // Percorre cada linha
            for (int elem : linha) {          // Percorre cada elemento
                System.out.print(elem + "\t"); // Imprime elemento separado por tab
            }
            System.out.println();             // Quebra de linha após cada linha
        }
    }

    // Função principal
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  // Scanner para leitura de entrada

        System.out.print("Digite o tamanho N da matriz NxN: ");
        int n = sc.nextInt();  // Lê o tamanho da matriz

        int[][] A = new int[n][n];  // Cria matriz A
        int[][] B = new int[n][n];  // Cria matriz B

        // Lê elementos da matriz A
        System.out.println("Digite os elementos da matriz A:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                A[i][j] = sc.nextInt();
            }
        }

        // Lê elementos da matriz B
        System.out.println("Digite os elementos da matriz B:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                B[i][j] = sc.nextInt();
            }
        }

        // Imprime matrizes de entrada
        imprimirMatriz(A, "Matriz A");
        imprimirMatriz(B, "Matriz B");

        // Multiplica as matrizes usando as funções soma e multiplicação
        int[][] C = multiplicarMatrizes(A, B);

        // Imprime matriz resultado
        imprimirMatriz(C, "Matriz Resultado C");
    }
}

