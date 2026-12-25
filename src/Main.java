import Payment.Payment;
import Products.Product;
import enums.OrderStatus;
import Payment.CashOnDelivery;
import Payment.CardPayment;
import Payment.WalletPayment;

import java.util.List;
import java.util.Scanner;


public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Store store = new Store();

    public static void main(String[] args) {

        int choice = -1;
        while(choice !=0){
            printMenu();
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
                handle(choice);
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
                choice = -1;
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("===== ShopEase Order Manager =====");
        System.out.println("1. View products");
        System.out.println("2. Create new order");
        System.out.println("3. Add product to order");
        System.out.println("4. Remove product from order");
        System.out.println("5. View order details");
        System.out.println("6. Pay for order");
        System.out.println("7. Ship order");
        System.out.println("8. Mark order as delivered");
        System.out.println("9. Cancel order");
        System.out.println("10. View all orders");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    private static void handle(int choice){
        switch (choice) {
              case 1:  viewProducts();   break;
              case 2:  createOrder();    break;
              case 3:  addProduct();     break;
              case 4:  removeProduct();  break;
              case 5:  viewOrder();      break;
              case 6:  payOrder();       break;
              case 7:  shipOrder();      break;
              case 8:  deliverOrder();   break;
              case 9:  cancelOrder();    break;
              case 10: viewAllOrders();  break;
              case 0:  System.out.println("Goodbye!"); break;
              default:
                 System.out.println("Error: Invalid option. Please choose a number from the menu.");
        }
    }

    private static void viewProducts() {
        System.out.println("--- Product Catalog ---");
        System.out.printf("%-4s %-18s %8s  %s%n", "ID", "Name", "Price", "Pricing");
        for (Product p : store.getCatalog()) {
            System.out.printf("%-4s %-18s %8s  %s%n",
                    p.getId(), p.getName(), money(p.getBasePrice()), p.getPricingNote());
        }
    }

    private static void createOrder(){
       String name = readLine("Customer name");
       Order order = store.creareOrder(name);
        System.out.println("Order " + order.getOrderId() + " created for "
                + order.getCustomerName() + ". Status: " + order.getStatus());
    }

    private static void addProduct(){
        Order order = store.findOrder(readLine("Order ID: "));
        Product product = store.findProduct(readLine("Product ID: "));
        int quantity = readInt("Quantity: ");
        orderItem item = order.addItem(product, quantity);
        System.out.println("Added " + quantity + " x " + product.getName() + " to "
                + order.getOrderId() + ". Now: quantity " + item.getQuantity()
                + ", line total " + money(item.getTotal()));
    }

    private static void removeProduct(){
        Order order = store.findOrder(readLine("Order ID: "));   // يبحث فوراً
        String productId = readLine("Product ID: ").trim();

        order.removeItem(productId);
        System.out.println("Removed " + productId + " from " + order.getOrderId()
                + ". New total: " + money(order.calculateTotal()));

    }

    private static void viewOrder() {
        Order order = store.findOrder(readLine("Order ID: "));
        String line = "----------------------------------------------";

        System.out.println(line);
        System.out.println("Order: " + order.getOrderId() + " Customer: " + order.getCustomerName());
        System.out.println("Status: " + order.getStatus() + " (" + order.getStatus().getLabel() + ")");
        System.out.println(line);

        if (order.getItems().isEmpty()) {
            System.out.println("(no items yet)");
        } else {
            System.out.printf("%-3s %-18s %4s %11s%n", "#", "Product", "Qty", "Line Total");
            int number = 1;
            for (orderItem item : order.getItems()) {
                System.out.printf("%-3d %-18s %4d %11s%n",
                        number++, item.getProduct().getName(),
                        item.getQuantity(), money(item.getTotal()));
            }
        }

        System.out.println(line);
        System.out.println("Order total: " + money(order.calculateTotal()));

        if (!order.getPaymentMethodName().isEmpty()) {
            System.out.println("Payment method: " + order.getPaymentMethodName());
            System.out.println("Payment fee: " + money(order.getPaymentFee()));
            System.out.println("Amount charged: " + money(order.getAmountPaid()));
        }
    }

    private static void payOrder(){
        Order order = store.findOrder(readLine("Order ID: "));
        double total = order.calculateTotal();
        System.out.println("Order total: " + money(total));

        Payment method = choosePaymentMethod();

        if (order.pay(method)) {
            System.out.println("Payment accepted by " + order.getPaymentMethodName());
            System.out.println("Order total: " + money(total));
            System.out.println("Fee: " + money(order.getPaymentFee()));
            System.out.println("Amount charged: " + money(order.getAmountPaid()));
            System.out.println("New status: " + order.getStatus());
        } else {
            System.out.println("Payment declined by " + method.getName()
                    + ". Order " + order.getOrderId() + " is still PENDING.");
        }
    }

    private static void shipOrder(){
        Order order = store.findOrder(readLine("Order ID: "));
        order.ship();
        System.out.println("order" + order.getOrderId() +"is now" +order.getStatus()    );
    }
    private static void deliverOrder(){
        Order order = store.findOrder(readLine("Order ID: "));
        order.deliver();
        System.out.println("order" + order.getOrderId() +"is now" +order.getStatus()    );
    }

    private static void cancelOrder() {
        Order order = store.findOrder(readLine("Order ID: "));   // يبحث فوراً
        double refund = order.cancel();

        System.out.println("Order " + order.getOrderId() + " is now " + order.getStatus() + ".");
        if (refund > 0) {
            System.out.println("Refund: " + money(refund));
            System.out.println("Payment fee not refunded: " + money(order.getPaymentFee()));
        } else {
            System.out.println("No refund needed.");
        }
    }

    private static void viewAllOrders() {
        List<Order> all = store.getOrders();

        if (all.isEmpty()) {
            System.out.println("No orders yet.");
            return;
        }

        for (Order o : all) {
            System.out.println(o.getOrderId() + " | " + o.getCustomerName()
                    + " | lines: " + o.getItems().size()
                    + " | total: " + money(o.calculateTotal())
                    + " | " + o.getStatus());
        }
    }


    //helpers
    private static String money(double amount) {
        return String.format("%.2f", amount);
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private static int readInt(String prompt) {
        return Integer.parseInt(readLine(prompt).trim());
    }

    private static Payment choosePaymentMethod() {
        System.out.println("Payment method:");
        System.out.println("1. Cash on Delivery");
        System.out.println("2. Card");
        System.out.println("3. Wallet");
        int option = readInt("Choose payment method: ");

        Payment method;
        switch (option) {
            case 1:
                method = new CashOnDelivery();
                break;
            case 2:
                String holder = readLine("Card holder name: ");
                String number = readLine("Card number: ");
                double limit = readDouble("Available limit: ");
                method = new CardPayment(holder, number, limit);
                break;
            case 3:
                String phone = readLine("Wallet phone: ");
                double balance = readDouble("Wallet balance: ");
                method = new WalletPayment(phone, balance);
                break;
            default:
                throw new IllegalArgumentException("Invalid payment method.");
        }
        return method;
    }

    private static double readDouble(String prompt) {
        return Double.parseDouble(readLine(prompt).trim());
    }



}