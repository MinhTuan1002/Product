import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;

public class ProductManager {
    private LinkedList<Product> products = new LinkedList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public void updateProduct(int id, String newName, double newPrice) {
        for (Product p : products) {
            if (p.getId() == id) {
                p.setName(newName);
                p.setPrice(newPrice);
                return;
            }
        }
        System.out.println("Không tìm thấy sản phẩm có id = " + id);
    }

    public void removeProduct(int id) {
        products.removeIf(p -> p.getId() == id);
    }

    public void displayProducts() {
        for (Product p : products) {
            System.out.println(p);
        }
    }

    public void searchByName(String name) {
        for (Product p : products) {
            if (p.getName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println(p);
            }
        }
    }

    public void sortByPriceAscending() {
        Collections.sort(products, Comparator.comparingDouble(Product::getPrice));
    }

    public void sortByPriceDescending() {
        Collections.sort(products, Comparator.comparingDouble(Product::getPrice).reversed());
    }
}
