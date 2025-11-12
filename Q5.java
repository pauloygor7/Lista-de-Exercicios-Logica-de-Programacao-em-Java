import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Digite quantos termos da sequência deseja (n maior ou igaul a 1): ");
        int n = scan.nextInt();

        if (n < 1) {
            System.out.println("Valor inválido!");
        } else {
            int a = 0, b = 1, cont = 1;
            System.out.print("Sequência de Fibonacci: ");
            while (cont <= n) {
                System.out.print(a + " ");
                int proximo = a + b;
                a = b;
                b = proximo;
                cont++;
            }
        }

        scan.close();
    }
}
