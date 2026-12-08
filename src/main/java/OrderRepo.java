import java.util.List;

public interface OrderRepo {
    public void addOrder(Order order);
    public Order findById(String id);
    public void removeById(String id);
    public List<Order> getAllOrders();
}
