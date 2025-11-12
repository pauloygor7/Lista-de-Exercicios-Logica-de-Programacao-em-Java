import java.util.Scanner;

public class Q8 {
    static void selectionSort(int[] vetor) {
        for (int i = 0; i < vetor.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < vetor.length; j++) {
                if (vetor[j] < vetor[min])
                    min = j;
            }
            int numero = vetor[i];
            vetor[i] = vetor[min];
            vetor[min] = numero;
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Tamanho do vetor: ");
        int n = scan.nextInt();
        int[] vetor = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Número na posição " + i + "do vetor: ");
            vetor[i] = scan.nextInt();
        }

        System.out.print("Antes da ordenação: ");
        for (int num : vetor)
            System.out.print(num + " ");

        selectionSort(vetor);

        System.out.println();
        System.out.print("Depois da ordenação: ");
        for (int num : vetor)
            System.out.print(num + " ");
        scan.close();
    }
}
