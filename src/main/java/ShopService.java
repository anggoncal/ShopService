import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ShopService {

    private final ProductRepo productRepo;
    private final OrderRepo orderRepo;
    private int nextOrderNumber = 1;

    public ShopService(ProductRepo productRepo, OrderRepo orderRepo) {
        this.productRepo = productRepo;
        this.orderRepo = orderRepo;
    }

    public void placeOrder(Map<String, Integer> quantitiesByProductId) {
        List<Product> products = new ArrayList<>();
        List<OrderItem> orderItems = new ArrayList<>();

        for (String productId : quantitiesByProductId.keySet()) {
            Product product = productRepo.findById(productId);
            if (product == null) {
                System.out.println("Product not found.");
                return;
            }

            int quantity = quantitiesByProductId.get(productId);
            OrderItem item = new OrderItem(product, quantity);
            orderItems.add(item);
        }

        Order order = new Order(String.valueOf(nextOrderNumber), orderItems);
        orderRepo.addOrder(order);
        nextOrderNumber++;
    }
}
