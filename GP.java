public class GP extends Progression {
    private int firstTerm;
    private int ratio;
    private int nTerms;

    public GP(int firstTerm, int ratio, int nTerms) {
        this.firstTerm = firstTerm;
        this.ratio = ratio;
        this.nTerms = nTerms;
    }

    public void printProgression() {
        int term = firstTerm;
        for (int i = 0; i < nTerms; i++) {
            System.out.print(term + " ");
            term *= ratio;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        GP gp = new GP(2, 3, 10); // First term=2, ratio=3, 10 terms
        gp.printProgression();
    }
} 
