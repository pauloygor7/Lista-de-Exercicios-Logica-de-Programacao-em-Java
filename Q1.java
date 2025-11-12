import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        try {
            System.out.print("Digite um número inteiro: ");
            int num = scan.nextInt();

            if (num % 2 == 0) {
                System.out.println("Par");
            } else {
                System.out.println("Ímpar");
            }
        } catch (Exception e) {
            System.out.println("Entrada inválida! Digite um número inteiro.");
        }

        scan.close();
    }
}
