
import java.util.*;

public class Solution {

    public static String biggerIsGreater(String w) {

        char[] arr = w.toCharArray();
        int n = arr.length;

        // Step 1: Find the pivot
        int i = n - 2;

        while (i >= 0 && arr[i] >= arr[i + 1]) {
            i--;
        }

        // No greater permutation exists
        if (i < 0) {
            return "no answer";
        }

        // Step 2: Find the next greater character
        int j = n - 1;

        while (arr[j] <= arr[i]) {
            j--;
        }

        // Swap the characters
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

        // Step 3: Reverse the right part
        int left = i + 1;
        int right = n - 1;

        while (left < right) {

            temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        return new String(arr);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            String w = sc.next();

            System.out.println(biggerIsGreater(w));
        }

        sc.close();
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna