import java.util.*;

public class ProductManager {
    private List<Product> products = new ArrayList<>();

    // Thêm sản phẩm
    public void addProduct(Product product) {
        products.add(product);
    }

    public void editProduct(int id, String newName, double newPrice) {
        for (Product p : products) {
            if (p.getId() == id) {
                p.setName(newName);
                p.setPrice(newPrice);
                return;
            }
        }
        System.out.println("Không tìm thấy sản phẩm với id = " + id);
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
            if (p.getName().equalsIgnoreCase(name)) {
                System.out.println(p);
            }
        }
    }

    public void sortAscending() {
        products.sort(Comparator.comparingDouble(Product::getPrice));
    }

    public void sortDescending() {
        products.sort((p1, p2) -> Double.compare(p2.getPrice(), p1.getPrice()));
    }
}
