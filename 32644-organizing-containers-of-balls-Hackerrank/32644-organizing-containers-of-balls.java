
import java.util.*;

public class Solution {

    public static String organizingContainers(List<List<Integer>> container) {

        int n = container.size();

        long[] containerSum = new long[n];
        long[] ballSum = new long[n];

        // Calculate row sums and column sums
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                containerSum[i] += container.get(i).get(j);
                ballSum[j] += container.get(i).get(j);
            }
        }

        // Sort both arrays
        Arrays.sort(containerSum);
        Arrays.sort(ballSum);

        // Compare both arrays
        for (int i = 0; i < n; i++) {
            if (containerSum[i] != ballSum[i]) {
                return "Impossible";
            }
        }

        return "Possible";
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int q = sc.nextInt();

        while (q-- > 0) {

            int n = sc.nextInt();

            List<List<Integer>> container = new ArrayList<List<Integer>>();

            for (int i = 0; i < n; i++) {

                List<Integer> row = new ArrayList<Integer>();

                for (int j = 0; j < n; j++) {
                    row.add(sc.nextInt());
                }

                container.add(row);
            }

            System.out.println(organizingContainers(container));
        }

        sc.close();
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna