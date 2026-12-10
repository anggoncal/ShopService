import java.math.BigDecimal;

public record OrderItem(Product product, int quantity) {

    public BigDecimal subtotal() {
        BigDecimal price = product.price();
        BigDecimal amount = BigDecimal.valueOf(quantity);

        return price.multiply(amount);
    }
}