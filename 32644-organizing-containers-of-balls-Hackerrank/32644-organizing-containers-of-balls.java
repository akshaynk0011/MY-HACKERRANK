
import java.util.*;

public class Solution {

    public static long taumBday(int b, int w, int bc, int wc, int z) {

        long blackCost = Math.min(bc, (long) wc + z);
        long whiteCost = Math.min(wc, (long) bc + z);

        return (long) b * blackCost + (long) w * whiteCost;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int b = sc.nextInt();
            int w = sc.nextInt();

            int bc = sc.nextInt();
            int wc = sc.nextInt();
            int z = sc.nextInt();

            System.out.println(taumBday(b, w, bc, wc, z));
        }

        sc.close();
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna