import java.util.Scanner;

public class Q6 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Quantos números deseja inserir (1 a 100): ");
        int n = scan.nextInt();

        if (n < 1 || n > 100) {
            System.out.println("Valor inválido!");
        }

        double[] vetor = new double[n];
        double soma = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            vetor[i] = scan.nextDouble();
            soma += vetor[i];
        }

        double media = soma / n;
        double min = vetor[0], max = vetor[0];

        for (double num : vetor) {
            if (num < min)
                min = num;
            if (num > max)
                max = num;
        }

        System.out.printf("Soma = %.2f | Média = %.2f | Mínimo = %.2f | Máximo = %.2f%n",
                soma, media, min, max);

        scan.close();
    }
}
