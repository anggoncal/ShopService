import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;

class ProductRepoTest {

    @Test
    void addProduct_shouldStoreProduct() {
        ProductRepo repo = new ProductRepo();
        Product product = new Product(
                "Keyboard",
                new BigDecimal("40.00"),
                "p1",
                "Its a keyboard"
        );

        repo.addProduct(product);
        System.out.println(repo.getAllProducts());

        assertThat(repo.getAllProducts()).containsExactly(product);
    }

    @Test
    void findById_shouldReturnProduct() {
        ProductRepo repo = new ProductRepo();
        Product product = new Product(
                "Keyboard",
                new BigDecimal("40.00"),
                "p1",
                "Its a keyboard"
        );

        repo.addProduct(product);
        System.out.println(repo.getAllProducts());

        assertThat(repo.findById(product.id())).isEqualTo(product);
    }

    @Test
    void removeById_shouldRemoveProduct() {
        ProductRepo repo = new ProductRepo();
        Product product = new Product(
                "Keyboard",
                new BigDecimal("40.00"),
                "p1",
                "Its a keyboard"
        );

        repo.addProduct(product);
        repo.removeById(product.id());
        System.out.println(repo.getAllProducts());

        assertThat(repo.getAllProducts() == null);
    }

    @Test
    void getAllProducts_shouldReturnAllProducts() {
        ProductRepo repo = new ProductRepo();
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

        repo.addProduct(product1);
        repo.addProduct(product2);
        repo.addProduct(product3);
        System.out.println(repo.getAllProducts());

        assertThat(repo.getAllProducts()).containsExactly(product1, product2, product3);
    }
}
