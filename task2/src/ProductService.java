import java.util.ArrayList;

public class ProductService {
    private ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product p) {
        products.add(p);
    }

    public void showAllProducts() {
        for (Product p : products) {
            p.display();
            System.out.println("-----------");
        }
    }
}