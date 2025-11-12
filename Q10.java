import java.util.ArrayList;
import java.util.Scanner;

public class Q10 {
    static ArrayList<Integer> lista = new ArrayList<>();
    static Scanner scan = new Scanner(System.in);

    static void inserir() {
        System.out.print("Digite um número: ");
        lista.add(scan.nextInt());
    }

    static void listar() {
        if (lista.isEmpty())
            System.out.println("Lista vazia!");
        else
            System.out.println("Números: " + lista);
    }

    static void somar() {
        int soma = 0;
        for (int n : lista)
            soma += n;
        System.out.println("Soma dos números: " + soma);
    }

    static void limpar() {
        lista.clear();
        System.out.println("Lista limpa!");
    }

    public static void main(String[] args) {
        int opcao;
        System.out.println();
        do {
            System.out.println("--- MENU ---");
            System.out.println("(1) Inserir número");
            System.out.println("(2) Listar números");
            System.out.println("(3) Somar números");
            System.out.println("(4) Limpar lista");
            System.out.println("(0) Sair");
            System.out.print("Escolha: ");
            opcao = scan.nextInt();

            switch (opcao) {
                case 1 -> inserir();
                case 2 -> listar();
                case 3 -> somar();
                case 4 -> limpar();
                case 0 -> System.out.println("Encerrando!");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
}
