
import java.util.*;

public class Solution {

    public static int jumpingOnClouds(List<Integer> c) {

        int jumps = 0;
        int i = 0;

        while (i < c.size() - 1) {

            // Jump 2 steps if the next-next cloud is safe
            if (i + 2 < c.size() && c.get(i + 2) == 0) {
                i += 2;
            } else {
                i++;
            }

            jumps++;
        }

        return jumps;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        List<Integer> c = new ArrayList<Integer>();

        for (int i = 0; i < n; i++) {
            c.add(sc.nextInt());
        }

        System.out.println(jumpingOnClouds(c));

        sc.close();
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna