
import java.util.*;

public class Solution {

    public static int equalizeArray(List<Integer> arr) {

        Map<Integer, Integer> frequency = new HashMap<Integer, Integer>();

        int maxFrequency = 0;

        // Count frequency of each element
        for (int i = 0; i < arr.size(); i++) {

            int num = arr.get(i);

            int count = frequency.getOrDefault(num, 0) + 1;

            frequency.put(num, count);

            maxFrequency = Math.max(maxFrequency, count);
        }

        // Delete all elements except the most frequent ones
        return arr.size() - maxFrequency;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        List<Integer> arr = new ArrayList<Integer>();

        for (int i = 0; i < n; i++) {
            arr.add(sc.nextInt());
        }

        System.out.println(equalizeArray(arr));

        sc.close();
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna