import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderMapRepo implements OrderRepo {

    private final Map<String, Order> orders = new HashMap<>();

    @Override
    public void addOrder(Order order) {
        orders.put(order.id(), order);
    }

    @Override
    public Order findById(String id) {
        return orders.get(id);
    }

    @Override
    public void removeById(String id) {
        orders.remove(id);
    }

    @Override
    public List<Order> getAllOrders() {
        return List.copyOf(orders.values());
    }
}
