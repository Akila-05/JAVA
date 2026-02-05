public class AP extends Progression {
    private int firstTerm;
    private int difference;
    private int nTerms;

    public AP(int firstTerm, int difference, int nTerms) {
        this.firstTerm = firstTerm;
        this.difference = difference;
        this.nTerms = nTerms;
    }

    public void printProgression() {
        int term = firstTerm;
        for (int i = 0; i < nTerms; i++) {
            System.out.print(term + " ");
            term += difference;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        AP ap = new AP(2, 3, 10); // First term=2, difference=3, 10 terms
        ap.printProgression();
    }
}