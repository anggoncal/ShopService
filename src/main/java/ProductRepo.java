import java.util.ArrayList;
import java.util.List;

public class ProductRepo {
    private final List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeById(String id) {
        Product product = findById(id);

        if (product == null) return;
        products.remove(product);
    }

    public Product findById(String id) {
        for (Product product : products) {
            String productId = product.id();

            if (productId.equals(id)) {
                return product;
            }
        }

        return null;
    }

    public List<Product> getAllProducts() {
        return List.copyOf(products);
    }
}
