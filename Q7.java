import java.util.Scanner;

public class Q7 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Quantos números terá o vetor? ");
        int n = scan.nextInt();

        int[] vetor = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Número na posição " + i + "do vetor: ");
            vetor[i] = scan.nextInt();
        }

        System.out.print("Digite o número a procurar: ");
        int x = scan.nextInt();

        int cont = 0;
        for (int num : vetor) {
            if (num == x)
                cont++;
        }

        System.out.println("O número " + x + " aparece " + cont + " vezes.");
        scan.close();
    }
}
