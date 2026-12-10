import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import static org.assertj.core.api.Assertions.assertThat;

import static org.junit.jupiter.api.Assertions.*;

class ShopServiceTest {

    @Test
    void placeOrder_shouldSaveOrderForExistingProduct() {
        ProductRepo productRepo = new ProductRepo();
        OrderMapRepo orderMapRepo = new OrderMapRepo();
        ShopService shopService = new ShopService(productRepo, orderMapRepo);
        Product keyboard = new Product(
                "Keyboard", new BigDecimal("40.00"), "p1", "A keyboard"
        );
        OrderItem expectedItem = new OrderItem(keyboard, 2);
        Order expectedOrder = new Order("1", List.of(expectedItem));

        productRepo.addProduct(keyboard);
        shopService.placeOrder(Map.of("p1", 2));
        assertThat(orderMapRepo.getAllOrders()).containsExactly(expectedOrder);
    }

    @Test
    void placeOrder_shouldUseTheQuantityForEachProduct() {
        ProductRepo productRepo = new ProductRepo();
        OrderMapRepo orderMapRepo = new OrderMapRepo();
        ShopService shopService = new ShopService(productRepo, orderMapRepo);
        Product keyboard = new Product(
                "Keyboard", new BigDecimal("40.00"), "p1", "A keyboard"
        );
        Product mouse = new Product(
                "Mouse", new BigDecimal("20.00"), "p2", "A Mouse"
        );
        productRepo.addProduct(keyboard);
        productRepo.addProduct(mouse);

        shopService.placeOrder(Map.of("p1", 3, "p2", 2));

        Order savedOrder = orderMapRepo.findById("1");
        System.out.println(savedOrder.items());
        assertThat(savedOrder.items()).containsExactlyInAnyOrder(
                new OrderItem(keyboard, 3),
                new OrderItem(mouse, 2)
        );
    }

    @Test
    void placeOrder_shouldNotSaveOrderWhenProductIsMissing() {
        ProductRepo productRepo = new ProductRepo();
        OrderMapRepo orderMapRepo = new OrderMapRepo();
        ShopService shopService = new ShopService(productRepo, orderMapRepo);

        Product keyboard = new Product(
                "Keyboard", new BigDecimal("40.00"), "p1", "A keyboard"
        );
        productRepo.addProduct(keyboard);

        shopService.placeOrder(Map.of("p1", 1, "missing", 1));

        assertThat(orderMapRepo.getAllOrders()).isEmpty();
    }

    @Test
    void placeOrder_shouldSaveTwoOrdersWithDifferentIds() {
        ProductRepo productRepo = new ProductRepo();
        OrderMapRepo orderMapRepo = new OrderMapRepo();
        ShopService shopService = new ShopService(productRepo, orderMapRepo);

        Product keyboard = new Product(
                "Keyboard", new BigDecimal("40.00"), "p1", "A keyboard"
        );
        productRepo.addProduct(keyboard);

        shopService.placeOrder(Map.of("p1", 1));
        shopService.placeOrder(Map.of("p1", 2));

        Order firstOrder = new Order("1", List.of(new OrderItem(keyboard, 1)));
        Order secondOrder = new Order("2", List.of(new OrderItem(keyboard, 2)));

        assertThat(orderMapRepo.getAllOrders())
                .containsExactlyInAnyOrder(firstOrder, secondOrder);
    }
}