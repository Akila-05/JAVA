public class CreditCard {
    protected String customer;
    protected String bank;
    protected String account;
    protected double limit;
    protected double balance;

    public CreditCard(String customer, String bank, String account, double limit) {
        this.customer = customer;
        this.bank = bank;
        this.account = account;
        this.limit = limit;
        this.balance = 0.0;
    }

    public boolean charge(double price) {
        if (price < 0) return false;
        if (balance + price > limit) return false;
        balance += price;
        return true;
    }

    public void makePayment(double amount) {
        if (amount > 0) balance -= amount;
    }

    public double getBalance() {
        return balance;
    }
}