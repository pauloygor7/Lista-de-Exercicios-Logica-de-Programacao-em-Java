import java.util.Scanner;

public class Q3 {
    static int max(int a, int b, int c) {
        return Math.max(a, Math.max(b, c));
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Digite três números inteiros: ");
        int a = scan.nextInt(), b = scan.nextInt(), c = scan.nextInt();

        System.out.println("Maior número: " + max(a, b, c));
        scan.close();
    }
}
