package Payment;

public class CashOnDelivery implements Payment{

    private static final double FEE = 25.00;
    private static final double MAX_AMOUNT = 5000.00;

    @Override
    public String getName() {
        return "CashOnDelivery";
    }

    @Override
    public double calculateFee(double orderTotal) {
        return FEE;
    }

    @Override
    public boolean pay(double amount) {
        return amount <= MAX_AMOUNT;
    }
}
