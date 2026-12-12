package dsa.arrays;
import java.util.*;

public class LeadersInAnArr {
    public List<Integer> leaders(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        int n = nums.length;

        // Traverse from the right, so the last element is always a leader.
        int max = nums[n - 1];
        ans.add(nums[n - 1]);
        for(int i = n - 2; i >= 0; i--) {
            if(nums[i] > max) {
                ans.add(nums[i]);
                max = nums[i];
            }
        }

        Collections.reverse(ans);

        return ans;
    }

    public static void main(String[] args) {
        LeadersInAnArr solution = new LeadersInAnArr();

        int[][] testCases = {
            {16, 17, 4, 3, 5, 2},
            {1, 2, 3, 4, 5},
            {5, 4, 3, 2, 1},
            {10, 10, 10, 10},
            {7},
            {1, 17, 5, 2, 3, 4, 12}
        };

        List<List<Integer>> expected = Arrays.asList(
            Arrays.asList(17, 5, 2),
            Arrays.asList(5),
            Arrays.asList(5, 4, 3, 2, 1),
            Arrays.asList(10),
            Arrays.asList(7),
            Arrays.asList(17, 12)
        );

        for (int i = 0; i < testCases.length; i++) {
            List<Integer> actual = solution.leaders(testCases[i]);
            if (!actual.equals(expected.get(i))) {
                System.out.println("Test case " + (i + 1) + " failed: expected " +
                        expected.get(i) + ", got " + actual);
                return;
            }
        }

        System.out.println("All test cases passed.");
    }
}
