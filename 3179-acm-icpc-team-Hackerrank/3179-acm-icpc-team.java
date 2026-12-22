
import java.util.*;

public class Solution {

    public static List<Integer> acmTeam(List<String> topic) {

        int n = topic.size();

        int maxTopics = 0;
        int teamCount = 0;

        // Check every possible pair
        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                int count = 0;

                // Count topics known by either person
                for (int k = 0; k < topic.get(i).length(); k++) {

                    if (topic.get(i).charAt(k) == '1' ||
                        topic.get(j).charAt(k) == '1') {

                        count++;
                    }
                }

                // Update maximum topics and team count
                if (count > maxTopics) {
                    maxTopics = count;
                    teamCount = 1;
                } else if (count == maxTopics) {
                    teamCount++;
                }
            }
        }

        List<Integer> result = new ArrayList<Integer>();

        result.add(maxTopics);
        result.add(teamCount);

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        List<String> topic = new ArrayList<String>();

        for (int i = 0; i < n; i++) {
            topic.add(sc.next());
        }

        List<Integer> result = acmTeam(topic);

        System.out.println(result.get(0));
        System.out.println(result.get(1));

        sc.close();
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna