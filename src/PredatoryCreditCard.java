// ...existing code...
public class PredatoryCreditCard extends CreditCard {
    private double apr; // annual percentage rate (e.g. 0.24 for 24%)
    private double minPaymentRate; // fraction of balance (e.g. 0.05)
    private double lateFee;
    private double paymentMade;

    // New fields to track monthly charge count and extra-fee
    private int chargesThisMonth = 0;
    private static final int FREE_CHARGES = 10;
    private static final double EXTRA_CHARGE_FEE = 1.0;

    public PredatoryCreditCard(String customer, String bank, String account, double limit,
                               double apr, double minPaymentRate, double lateFee) {
        super(customer, bank, account, limit);
        this.apr = apr;
        this.minPaymentRate = minPaymentRate;
        this.lateFee = lateFee;
        this.paymentMade = 0.0;
    }

    @Override
    public boolean charge(double price) {
        // Count every call to charge for the month
        chargesThisMonth++;
        // After 10 calls, each additional call incurs an extra $1 fee
        if (chargesThisMonth > FREE_CHARGES) {
            balance += EXTRA_CHARGE_FEE;
        }

        boolean success = super.charge(price);
        if (!success) {
            // penalty for denied charge
            balance += 5;
        }
        return success;
    }

    @Override
    public void makePayment(double amount) {
        super.makePayment(amount);
        if (amount > 0) paymentMade += amount;
    }

    public void processMonth() {
        if (balance > 0) {
            double monthlyRate = apr / 12.0;
            balance += balance * monthlyRate;
        }
        double minimumPayment = balance * minPaymentRate;
        if (paymentMade < minimumPayment) {
            balance += lateFee;
        }
        // reset monthly trackers
        paymentMade = 0.0;
        chargesThisMonth = 0;
    }
}
