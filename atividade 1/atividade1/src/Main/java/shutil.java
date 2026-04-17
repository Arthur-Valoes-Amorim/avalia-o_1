import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String nome = sc.nextLine();
        double preco = sc.nextDouble();
        int estoque = sc.nextInt();
        int venda = sc.nextInt();

        System.out.println("Produto: " + nome);
        System.out.printf("Preço: R$ %.2f%n", preco);
        System.out.println("Estoque antes da venda: " + estoque + " unidades");

        if (venda > estoque) {
            System.out.println("Estoque insuficiente para realizar a venda.");
        } else {
            estoque -= venda;
            System.out.println("Venda realizada: " + venda + " unidades");
            System.out.println("Estoque atualizado: " + estoque + " unidades");
        }

        sc.close();
    }
}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nome = sc.nextLine();
        double preco = sc.nextDouble();
        int estoque = sc.nextInt();
        int venda = sc.nextInt();

        System.out.println("Produto: " + nome);
        System.out.printf("Preço: R$ %.2f%n", preco);
        System.out.println("Estoque antes da venda: " + estoque + " unidades");

        if (venda > estoque) {
            System.out.println("Estoque insuficiente para realizar a venda.");
        } else {
            estoque -= venda;
            System.out.println("Venda realizada: " + venda + " unidades");
            System.out.println("Estoque atualizado: " + estoque + " unidades");
        }

        sc.close();
    }

