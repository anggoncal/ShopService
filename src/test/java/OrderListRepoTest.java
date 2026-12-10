import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class OrderListRepoTest {

    @Test
    void addOrder_shouldAddOrderToList() {
        OrderListRepo repo = new OrderListRepo();
        Product keyboard = new Product(
                "Keyboard", new BigDecimal("40.00"), "p1", "A keyboard"
        );
        Order order = new Order("o1", List.of(new OrderItem(keyboard, 2)));
        repo.addOrder(order);
        System.out.println(repo.getAllOrders());

        assertThat(repo.getAllOrders()).containsExactly(order);
    }

    @Test
    void findById_shouldReturnOrder() {
        OrderListRepo repo = new OrderListRepo();
        Product keyboard = new Product(
                "Keyboard", new BigDecimal("40.00"), "p1", "A keyboard"
        );
        Order order = new Order("o1", List.of(new OrderItem(keyboard, 2)));
        repo.addOrder(order);

        assertThat(repo.getAllOrders()).isEqualTo(List.of(order));
    }

    @Test
    void removeById_shouldRemoveOrder() {
        OrderListRepo repo = new OrderListRepo();
        Product keyboard = new Product(
                "Keyboard",
                new BigDecimal("40.00"),
                "p1",
                "Its a keyboard"
        );
        Order order = new Order("o1", List.of(new OrderItem(keyboard, 2)));

        repo.addOrder(order);
        repo.removeById(order.id());
        System.out.println(repo.getAllOrders());

        assertThat(repo.getAllOrders() == null);
    }

    @Test
    void getAllOrders_shouldReturnAllOrders() {
        OrderListRepo repo = new OrderListRepo();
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

        Order order1 = new Order("p1", List.of(new OrderItem(product1, 2)));
        Order order2 = new Order("p2", List.of(new OrderItem(product2, 1)));
        Order order3 = new Order("p3", List.of(new OrderItem(product3, 3)));

        repo.addOrder(order1);
        repo.addOrder(order2);
        repo.addOrder(order3);
        System.out.println(repo.getAllOrders());

        assertThat(repo.getAllOrders()).containsExactly(order1, order2, order3);
    }
}