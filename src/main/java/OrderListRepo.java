import java.util.ArrayList;
import java.util.List;

public class OrderListRepo implements OrderRepo {

    private final List<Order> orders = new ArrayList<>();

    @Override
    public void addOrder(Order order) {
        orders.add(order);
    }

    @Override
    public Order findById(String id) {
        for (Order order : orders) {
            String orderId = order.id();

            if (orderId.equals(id)) {
                return order;
            }
        }

        return null;
    }

    @Override
    public void removeById(String id) {
        Order order = findById(id);

        if (order == null) return;
        orders.remove(order);
    }

    @Override
    public List<Order> getAllOrders() {
        return List.copyOf(orders);
    }
}
