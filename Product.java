package loja.appjava;

/**
 *
 * @author Danielle
 */
public class Product {
    private String name;
    private double price;
    private int stock;

    public Product(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    // Getters
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    // Métodos de manipulação do estoque
    public void reduceStock(int quantity) {
        if (stock >= quantity) {
            stock -= quantity;
        } else {
            System.out.println("Estoque insuficiente para " + name);
        }
    }

    @Override
    public String toString() {
        return name + " - R$" + price + " (Estoque: " + stock + ")";
    }
}
