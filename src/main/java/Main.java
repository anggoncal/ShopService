import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    static void main() {
        OrderRepo orderRepo = new OrderMapRepo();
        ProductRepo productRepo = new ProductRepo();
        ShopService shopService = new ShopService(productRepo, orderRepo);

        Product product1 = new Product(
                "Keyboard",
                new BigDecimal("40.00"),
                "p1",
                "Its a keyboard"
        );
        Product product2 = new Product(
                "Mouse",
                new BigDecimal("20.00"),
                "p2",
                "Its a mouse"
        );
        Product product3 = new Product(
                "Screen",
                new BigDecimal("140.00"),
                "p3",
                "Its a screen"
        );
        productRepo.addProduct(product1);
        productRepo.addProduct(product2);
        productRepo.addProduct(product3);

        Scanner scanner = new Scanner(System.in);
        Map<String, Integer> cart = new HashMap<>();

        while (true) {
            System.out.println("Enter a product ID, or press Enter to finish adding items:");
            String productId = scanner.nextLine().trim();

            if (productId.isEmpty()) {
                break;
            }

            Product product = productRepo.findById(productId);

            if (product == null) {
                System.out.println("Product not found");
            } else {
                System.out.println(product);
                System.out.println("How many would you like to order?");
                int quantity = Integer.parseInt(scanner.nextLine());

                if (quantity <= 0) {
                    System.out.println("Quantity must be greater than zero");
                } else {
                    cart.put(productId, quantity);
                }
            }
        }

        if (cart.isEmpty()) {
            System.out.println("There are no items in the cart");
            return;
        }

        System.out.println("Cart: " + cart);
        System.out.println("Enter a product ID to remove, or press Enter to keep all items:");
        String idToRemove = scanner.nextLine().trim();

        if (!idToRemove.isEmpty()) {
            cart.remove(idToRemove);
        }

        if (cart.isEmpty()) {
            System.out.println("There are no items in the cart");
        } else {
            Order savedOrder = shopService.placeOrder(cart);
            if (savedOrder != null) {
                System.out.println("Total price for order: " + savedOrder.totalPrice() + " €");
            }
        }
    }
}