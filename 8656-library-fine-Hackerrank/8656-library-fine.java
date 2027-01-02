
import java.util.*;

public class Solution {

    public static int libraryFine(int d1, int m1, int y1,
                                  int d2, int m2, int y2) {

        // Returned in a later year
        if (y1 > y2) {
            return 10000;
        }

        // Returned in the same year but later month
        if (y1 == y2 && m1 > m2) {
            return 500 * (m1 - m2);
        }

        // Returned in the same month and year but later day
        if (y1 == y2 && m1 == m2 && d1 > d2) {
            return 15 * (d1 - d2);
        }

        // Returned on time or early
        return 0;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int d1 = sc.nextInt();
        int m1 = sc.nextInt();
        int y1 = sc.nextInt();

        int d2 = sc.nextInt();
        int m2 = sc.nextInt();
        int y2 = sc.nextInt();

        System.out.println(libraryFine(d1, m1, y1, d2, m2, y2));

        sc.close();
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna