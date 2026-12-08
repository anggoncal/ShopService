import java.util.ArrayList;
import java.util.List;

public class ShopService {

    private final ProductRepo productRepo;
    private final OrderRepo orderRepo;
    private int nextOrderNumber = 1;

    public ShopService(ProductRepo productRepo, OrderRepo orderRepo) {
        this.productRepo = productRepo;
        this.orderRepo = orderRepo;
    }

    public void placeOrder(List<String> productIds) {
        List<Product> products = new ArrayList<>();

        for (String productId : productIds) {
            Product product = productRepo.findById(productId);
            if (product == null) {
                System.out.println("Product not found.");
                return;
            }

            products.add(product);
        }

        Order order = new Order(String.valueOf(nextOrderNumber), products);
        orderRepo.addOrder(order);
        nextOrderNumber++;
    }
}
