
import java.util.*;

public class Solution {

    public static long repeatedString(String s, long n) {

        long countA = 0;

        // Count 'a' in the original string
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'a') {
                countA++;
            }
        }

        // Complete repetitions
        long repetitions = n / s.length();

        // Remaining characters
        long remaining = n % s.length();

        long total = countA * repetitions;

        // Count 'a' in the remaining part
        for (int i = 0; i < remaining; i++) {
            if (s.charAt(i) == 'a') {
                total++;
            }
        }

        return total;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.next();
        long n = sc.nextLong();

        System.out.println(repeatedString(s, n));

        sc.close();
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna