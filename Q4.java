import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Digite um número (0 a 20): ");
        int n = scan.nextInt();

        if (n < 0 || n > 20) {
            System.out.println("Número fora da faixa permitida!");
        } else {
            long fatorial = 1;
            for (int i = 2; i <= n; i++) {
                fatorial *= i;
            }
            System.out.println(n + "! = " + fatorial);
        }

        scan.close();
    }
}
