import Products.BulkProduct;
import Products.FragileProduct;
import Products.Product;
import Products.RegularProduct;

import java.util.ArrayList;
import java.util.List;

public class Store {

    private final List<Product> catalog;
    private final List<Order> orders;
    private int nextOrderNumber;

    public Store(){
    catalog = new ArrayList<>();
    orders = new ArrayList<>();
    nextOrderNumber = 1001;

    catalog.add(new RegularProduct("P1", "Wireless Mouse", 350.00));
    catalog.add(new BulkProduct("P2", "USB-C Cable", 120.00, 5, 10));
    catalog.add(new FragileProduct("P3", "Glass Vase", 480.00, 30.00));
    catalog.add(new BulkProduct("P4", "Notebook A5", 45.00, 10, 15));
    catalog.add(new RegularProduct("P5", "Desk Lamp", 900.00));
    catalog.add(new FragileProduct("P6", "Ceramic Mug Set", 260.00, 20.00));
    }

    public List<Product> getCatalog() {
        return catalog;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public Product findProduct(String productId) {
        if (productId != null) {
            String wanted = productId.trim();
            for (Product p : catalog) {
                if (p.getId().equalsIgnoreCase(wanted)) {
                    return p;
                }
            }
        }
        throw new IllegalArgumentException("Product not found: " + productId);
    }

    public Order creareOrder(String customerName){
        String Id = "ORD-" + nextOrderNumber;
        nextOrderNumber++;
        Order order =  new Order(Id, customerName);
        orders.add(order);
        return order;

    }

    public Order findOrder(String orderId) {
        if (orderId != null) {
            String wanted = orderId.trim();
            for (Order o : orders) {
                if (o.getOrderId().equalsIgnoreCase(wanted)) {
                    return o;
                }
            }
        }
        throw new IllegalArgumentException("Order not found: " + orderId);
    }
}
