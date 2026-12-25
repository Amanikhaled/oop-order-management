package Payment;

public interface Payment {

    String getName();
    double calculateFee(double orderTotal);
    boolean pay(double amount);


}
