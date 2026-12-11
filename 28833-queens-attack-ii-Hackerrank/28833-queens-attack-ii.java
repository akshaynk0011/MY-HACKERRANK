
import java.util.*;

public class Solution {

    public static int queensAttack(
        int n, int k, int r_q, int c_q,
        List<List<Integer>> obstacles
    ) {

        // Maximum distance in 8 directions
        int up = n - r_q;
        int down = r_q - 1;
        int right = n - c_q;
        int left = c_q - 1;

        int upRight = Math.min(up, right);
        int upLeft = Math.min(up, left);
        int downRight = Math.min(down, right);
        int downLeft = Math.min(down, left);

        // Check obstacles
        for (int i = 0; i < k; i++) {

            int r = obstacles.get(i).get(0);
            int c = obstacles.get(i).get(1);

            // Same column
            if (c == c_q) {

                if (r > r_q) {
                    up = Math.min(up, r - r_q - 1);
                } else {
                    down = Math.min(down, r_q - r - 1);
                }
            }

            // Same row
            else if (r == r_q) {

                if (c > c_q) {
                    right = Math.min(right, c - c_q - 1);
                } else {
                    left = Math.min(left, c_q - c - 1);
                }
            }

            // Diagonals
            else if (Math.abs(r - r_q) == Math.abs(c - c_q)) {

                if (r > r_q && c > c_q) {
                    upRight = Math.min(upRight, r - r_q - 1);
                } else if (r > r_q && c < c_q) {
                    upLeft = Math.min(upLeft, r - r_q - 1);
                } else if (r < r_q && c > c_q) {
                    downRight = Math.min(downRight, r_q - r - 1);
                } else {
                    downLeft = Math.min(downLeft, r_q - r - 1);
                }
            }
        }

        return up + down + left + right
             + upRight + upLeft + downRight + downLeft;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int r_q = sc.nextInt();
        int c_q = sc.nextInt();

        List<List<Integer>> obstacles = new ArrayList<List<Integer>>();

        for (int i = 0; i < k; i++) {

            int r = sc.nextInt();
            int c = sc.nextInt();

            List<Integer> position = new ArrayList<Integer>();
            position.add(r);
            position.add(c);

            obstacles.add(position);
        }

        System.out.println(
            queensAttack(n, k, r_q, c_q, obstacles)
        );

        sc.close();
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna