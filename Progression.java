public class Progression {
    protected int current;

    public Progression() {
        current = 0;
    }

    // Returns the next value in the progression
    public int nextValue() {
        return current++;
    }

    // Prints n values of the progression
    public void printProgression(int n) {
        for (int i = 0; i < n; i++) {
            System.out.print(nextValue() + " ");
        }
        System.out.println();
    }
} 
