import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        double n1 = scan.nextDouble();
        System.out.print("Digite o segundo número: ");
        double n2 = scan.nextDouble();
        System.out.print("Digite a operação (+ - * /): ");
        char opn = scan.next().charAt(0);

        switch (opn) {
            case '+':
                System.out.println("Resultado: " + (n1 + n2));
                break;
            case '-':
                System.out.println("Resultado: " + (n1 - n2));
                break;
            case '*':
                System.out.println("Resultado: " + (n1 * n2));
                break;
            case '/':
                if (n2 == 0)
                    System.out.println("Erro: divisão por zero!");
                else
                    System.out.println("Resultado: " + (n1 / n2));
                break;
            default:
                System.out.println("Operação inválida!");
        }

        scan.close();
    }
}
