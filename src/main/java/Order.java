import java.math.BigDecimal;
import java.util.List;

public record Order(String id, List<OrderItem> items) {

    public BigDecimal totalPrice() {
        BigDecimal totalPrice = BigDecimal.ZERO;
        for (OrderItem item : items) {
            BigDecimal totalPerItem = item.subtotal();
            totalPrice = totalPrice.add(totalPerItem);
        }

        return totalPrice;
    }
}
