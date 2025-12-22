import java.util.*;

public class CarbonPermutations {
    public static void main(String[] args) {
        char[] chars = {'c', 'a', 'r', 'b', 'o', 'n'};
        permute(chars, 0);
    }

    // Helper method to generate permutations
    private static void permute(char[] arr, int index) {
        if (index == arr.length - 1) {
            System.out.println(new String(arr));
            return;
        }
        for (int i = index; i < arr.length; i++) {
            swap(arr, index, i);
            permute(arr, index + 1);
            swap(arr, index, i); // backtrack
        }
    }

    // Swap helper
    private static void swap(char[] arr, int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}