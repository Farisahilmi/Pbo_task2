public class Main {
    public static void main(String[] args) {

        Product p1 = new Product("P01", "Laptop", 10000000, 5, Category.ELECTRONIC);

        p1.display();

        System.out.println("\nTambah stock 3...");
        p1.addStock(3);

        System.out.println("Jual 2...");
        p1.sell(2);

        System.out.println("Diskon 10%...");
        p1.applyDiscount(10);

        System.out.println("\nSetelah update:");
        p1.display();

        System.out.println("\nCek stok: " + (p1.isAvailable() ? "Tersedia" : "Habis"));
    }
}