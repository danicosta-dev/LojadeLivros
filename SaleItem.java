package loja.appjava;

/**
 *
 * @author Danielle
 */

public class SaleItem {
    private Product product;
    private int quantity;

    public SaleItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
        product.reduceStock(quantity);
    }

    public double getTotalPrice() {
        return product.getPrice() * quantity;
    }

    @Override
    public String toString() {
        return product.getName() + " x" + quantity + " = R$" + getTotalPrice();
    }
}
