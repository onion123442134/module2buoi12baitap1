public class Main {
    public static void main(String[] args) {
        ProductManager manager = new ProductManager();

        manager.addProduct(new Product(1, "iPhone", 1200));
        manager.addProduct(new Product(2, "Samsung", 1000));
        manager.addProduct(new Product(3, "Xiaomi", 500));

        System.out.println("Danh sách sản phẩm:");
        manager.displayProducts();

        System.out.println("\nSau khi sửa sản phẩm id=2:");
        manager.editProduct(2, "Samsung Galaxy", 950);
        manager.displayProducts();

        System.out.println("\nSau khi xóa sản phẩm id=3:");
        manager.removeProduct(3);
        manager.displayProducts();

        System.out.println("\nTìm sản phẩm theo tên 'iPhone':");
        manager.searchByName("iPhone");

        System.out.println("\nSắp xếp tăng dần theo giá:");
        manager.sortAscending();
        manager.displayProducts();

        System.out.println("\nSắp xếp giảm dần theo giá:");
        manager.sortDescending();
        manager.displayProducts();
    }
}
