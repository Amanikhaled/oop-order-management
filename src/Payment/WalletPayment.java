package Payment;

public class WalletPayment implements Payment{

    private final String phone;
    private final double balance;

    public WalletPayment(String phone, double balance) {
        this.phone = phone;
        this.balance = balance;
    }

    @Override
    public String getName() {
        return "";
    }

    @Override
    public double calculateFee(double orderTotal) {
        return 0;
    }

    @Override
    public boolean pay(double amount) {
        return false;
    }
}
