
import java.util.*;

public class Solution {

    public static String encryption(String s) {

        // Remove spaces
        s = s.replace(" ", "");

        int n = s.length();

        // Calculate rows and columns
        int rows = (int) Math.sqrt(n);
        int cols = rows;

        if (rows * cols < n) {
            cols++;
        }

        if (rows * cols < n) {
            rows++;
        }

        StringBuilder ans = new StringBuilder();

        // Read column by column
        for (int j = 0; j < cols; j++) {

            for (int i = 0; i < rows; i++) {

                int index = i * cols + j;

                if (index < n) {
                    ans.append(s.charAt(index));
                }
            }

            if (j < cols - 1) {
                ans.append(" ");
            }
        }

        return ans.toString();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        System.out.println(encryption(s));

        sc.close();
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna