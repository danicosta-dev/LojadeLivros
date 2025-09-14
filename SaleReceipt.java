package loja.appjava;
import java.util.ArrayList;
/**
 *
 * @author Danielle
 */
public class SaleReceipt {
    private ArrayList<SaleItem> items = new ArrayList<>();

    public void addItem(SaleItem item) {
        items.add(item);
    }

    public double calculateTotal() {
        double total = 0;
        for (SaleItem item : items) {
            total += item.getTotalPrice();
        }
        return total;
    }

    public void printReceipt() {
        System.out.println("\n=== Nota da Compra ===");
        for (SaleItem item : items) {
            System.out.println(item);
        }
        System.out.println("Total: R$" + calculateTotal());
        System.out.println("=======================");
    }
}
