package loja.appjava;
import java.util.Scanner;
/**
 *
 * @author Danielle
 */



public class LojaAppJava {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Criando o estoque
        Inventory inventory = new Inventory();
        inventory.addProduct(new Product("Livro Java", 50.0, 10));
        inventory.addProduct(new Product("Livro SQL", 40.0, 5));
        inventory.addProduct(new Product("Livro HTML", 30.0, 7));

        // Gerenciador de vendas
        SalesManager manager = new SalesManager();
        SaleReceipt receipt = manager.createSale();

        System.out.println("=== Bem-vindo à Loja de Livros ===");

        while (true) {
            inventory.listProducts();
            System.out.println("Escolha o produto (0 para finalizar): ");
            int choice = sc.nextInt();

            if (choice == 0) break;

            Product selected = inventory.getProduct(choice - 1);
            if (selected == null) {
                System.out.println("Produto inválido!");
                continue;
            }

            System.out.println("Quantidade: ");
            int qty = sc.nextInt();

            if (qty <= selected.getStock()) {
                receipt.addItem(new SaleItem(selected, qty));
                System.out.println("Produto adicionado ao carrinho!");
            } else {
                System.out.println("Estoque insuficiente!");
            }
        }

        receipt.printReceipt();
        sc.close();
    }
}
