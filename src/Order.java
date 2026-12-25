import Payment.Payment;
import Products.Product;
import enums.OrderStatus;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private final String orderId;
    private final String customerName;
    private final List<orderItem> items;
    private OrderStatus status;
    private String paymentMethodName;
    private double paymentFee;
    private  double amountPaid;


    public Order(String orderId, String customerName) {

        if(customerName == null || customerName.isBlank()){
            throw new IllegalArgumentException("customer name cannot be null");
        }
        this.orderId = orderId;
        this.customerName = customerName;
        this.items = new ArrayList();
        this.status=OrderStatus.PENDING;
        this.paymentMethodName ="";
        this.paymentFee=0;
        this.amountPaid=0;

    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public double getPaymentFee() {
        return paymentFee;
    }

    public List<orderItem> getItems() {
        return List.copyOf(items);
    }

    public String getPaymentMethodName() {
        return paymentMethodName;
    }

    private void changeStatus(OrderStatus next) {
        if (!status.canMove(next)) {
            throw new IllegalStateException(
                    "Cannot move order " + orderId + " from " + status + " to " + next + ".");
        }
        status = next;
    }

    public orderItem addItem(Product product, int quantity){
        if(status != OrderStatus.PENDING){
            throw new IllegalStateException("(“Items can only be changed while the order is PENDING. current status" + status);
        }
        if (product == null ){
            throw new IllegalArgumentException("Prrduct cannot be null");
        }
        if(quantity < 1 && quantity > 50){
            throw new IllegalArgumentException("quantity must be between 1 and 50");
        }

        for(orderItem item : items){
            if(item.getProduct().getId().equals(product.getId())){
                item.increaseQuantity(quantity);

                return item;
            }
        }

        orderItem newItem = new orderItem( product, quantity);
        items.add(newItem);
        return newItem;
    }

    public void removeItem(String productId) {
        if (status != OrderStatus.PENDING) {
            throw new IllegalStateException(
                    "Items can only be changed while the order is PENDING. Current status: " + status);
        }
        String wanted = productId.trim();
        for (orderItem item : items) {
            if (item.getProduct().getId().equalsIgnoreCase(wanted)) {
                items.remove(item);
                return;
            }
        }
        throw new IllegalArgumentException(
                "Product " + productId + " is not in order " + orderId + ".");
    }

    public double calculateTotal(){
        double total =0;
        for(orderItem item : items){
          total += item.getTotal();
            }
        return total;
    }

    public boolean pay(Payment method){

        if (method == null) {
            throw new IllegalArgumentException("Payment method must not be null.");
        }
        // 2) الطلب لازم يقدر ينتقل إلى PAID (أي يكون PENDING)
        if (!status.canMove(OrderStatus.PAID)) {
            throw new IllegalStateException(
                    "Cannot move order " + orderId + " from " + status + " to " + OrderStatus.PAID + ".");
        }
        // 3) الطلب لازم يحتوي على بند واحد على الأقل
        if (items.isEmpty()) {
            throw new IllegalStateException("Cannot pay for an empty order.");
        }

    double total= calculateTotal();
    double fee= method.calculateFee(total);
    double amount= total +fee;
    if (!method.pay(amount)){
        return false;
    }
        paymentMethodName = method.getName();
        paymentFee = fee;
        amountPaid = amount;
        status= OrderStatus.PAID;
        return true;
    }

    public void ship() {
        changeStatus(OrderStatus.SHIPPED);
    }

    public void deliver() {
        changeStatus(OrderStatus.DELIVERED);
    }

    public double cancel() {

        OrderStatus previous = status;
        changeStatus(OrderStatus.CANCELLED);
        if (previous == OrderStatus.PAID) {
            return amountPaid - paymentFee;
        }
        return 0.0;
    }
}


