public class Fibonacci {
    int n;

    public void printFibonacci() {
        int first = 0, second = 1, next;
        for (int i = 1; i <= n; i++) {
            System.out.print(first + " ");
            next = first + second;
            first = second;
            second = next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Fibonacci f = new Fibonacci();
        f.n = 10;
        f.printFibonacci();
    }
}
