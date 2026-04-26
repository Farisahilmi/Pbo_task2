public class Product {
    private String productId;
    private String name;
    private double price;
    private int stock;
    private Category category;

    public Product(String productId, String name, double price, int stock, Category category) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    // tambah stock
    public void addStock(int amount) {
        stock += amount;
    }

    // jual produk
    public void sell(int amount) {
        if (stock >= amount) {
            stock -= amount;
        } else {
            System.out.println("Stock tidak cukup!");
        }
    }

    // cek stock
    public boolean isAvailable() {
        return stock > 0;
    }

    // apply diskon
    public void applyDiscount(double percent) {
        price = price - (price * percent / 100);
    }

    // tampilkan detail
    public void display() {
        System.out.println("ID: " + productId);
        System.out.println("Nama: " + name);
        System.out.println("Harga: " + price);
        System.out.println("Stock: " + stock);
        System.out.println("Kategori: " + category);
    }
}