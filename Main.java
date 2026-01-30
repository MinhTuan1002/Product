public class Main {
    public static void main(String[] args) {
        ProductManager manager = new ProductManager();

        manager.addProduct(new Product(1, "Iphone", 20000));
        manager.addProduct(new Product(2, "Samsung", 15000));
        manager.addProduct(new Product(3, "Xiaomi", 10000));

        System.out.println("Danh sách sản phẩm:");
        manager.displayProducts();

        manager.updateProduct(2, "Samsung Galaxy", 18000);

        System.out.println("\nSau khi sửa:");
        manager.displayProducts();

        System.out.println("\nTìm sản phẩm chứa 'ip':");
        manager.searchByName("ip");

        System.out.println("\nSắp xếp tăng dần theo giá:");
        manager.sortByPriceAscending();
        manager.displayProducts();

        System.out.println("\nSắp xếp giảm dần theo giá:");
        manager.sortByPriceDescending();
        manager.displayProducts();

        manager.removeProduct(1);

        System.out.println("\nSau khi xóa id = 1:");
        manager.displayProducts();
    }
}
