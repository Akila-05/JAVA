import java.io.*;
import java.util.*;

public class CharFrequencyConsole {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter file path: ");
        String filePath = sc.nextLine();

        int[] freq = new int[26];

        // === Step 1: Read document ===
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            int ch;
            while ((ch = br.read()) != -1) {
                char c = Character.toUpperCase((char) ch);
                if (c >= 'A' && c <= 'Z') {
                    freq[c - 'A']++;
                }
            }
        }

        // === Step 2: Print ASCII Bar Chart ===
        System.out.println("\nCharacter Frequency Bar Chart:");
        for (int i = 0; i < 26; i++) {
            System.out.printf("%c | %3d : ", (char) ('A' + i), freq[i]);
            for (int j = 0; j < freq[i]; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
