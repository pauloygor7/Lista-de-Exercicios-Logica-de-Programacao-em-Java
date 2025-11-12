import java.util.Scanner;

public class Q9 {
    static int buscaBinaria(int[] v, int x) {
        int n = 0, fim = v.length - 1;
        while (n <= fim) {
            int meio = ((n + fim) / 2);
            if (v[meio] == x) {
                return meio;
            } else if (x < v[meio]) {
                fim = meio - 1;
            } else {
                n = meio + 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Tamanho do vetor: ");
        int n = scan.nextInt();
        int[] vetor = new int[n];

        System.out.println("Digite números em ordem crescente:");
        for (int i = 0; i < n; i++) {
            vetor[i] = scan.nextInt();
        }

        System.out.print("Número a buscar: ");
        int x = scan.nextInt();

        int posicao = buscaBinaria(vetor, x);
        if (posicao >= 0)
            System.out.println("Encontrado na posição " + posicao);
        else
            System.out.println("Não encontrado!");

        scan.close();
    }
}
