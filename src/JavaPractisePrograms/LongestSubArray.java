package JavaPractisePrograms;
import java.util.*;

class LongestSubArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter K:");
        int k = sc.nextInt();
        LongestSubArray obj = new LongestSubArray();
        int result = obj.longestSubarray(arr, k);
        System.out.println("Longest Subarray Length: " + result);
        sc.close();
    }

    public int longestSubarray(int[] arr, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int maxLength = 0;

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            // Case 1: Subarray starts from index 0
            if (sum == k) {
                maxLength = i + 1;
            }

            // Case 2: Check whether sum - k exists
            if (map.containsKey(sum - k)) {

                int length = i - map.get(sum - k);

                maxLength = Math.max(maxLength, length);
            }

            // Store only the first occurrence
            if (!map.containsKey(sum)) {
                map.put(sum, i);
            }
        }

        return maxLength;
    }
}

