
public class TestPredatoryCard {
    public static void main(String[] args) {
        PredatoryCreditCard card = new PredatoryCreditCard(
            "Akila",
            "ABC Bank",
            "1234-5678",
            5000,
            0.24, // APR = 24%
            0.05, // Minimum payment = 5%
            25    // Late fee
        );

        card.charge(1000);
        card.makePayment(20); // Less than minimum payment
        card.processMonth();

        System.out.println("Final Balance: " + card.getBalance());
    }
}