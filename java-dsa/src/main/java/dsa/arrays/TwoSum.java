package dsa.arrays;
import java.util.*;

public class TwoSum {
        public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        int[][] values = new int[n][2];

        int[] ans = new int[2];

        // Store each value with its original index.
        for(int i = 0; i < n; i++) {
            values[i][0] = nums[i];
            values[i][1] = i;
        }   

        // Sort by value so a pair can be found with two pointers.
        Arrays.sort(values, (a, b) -> Integer.compare(a[0], b[0]));

        int left = 0;
        int right = n - 1;

        for(int i = 0; i < n; i++) {
            int sum = values[left][0] + values[right][0];

            if(sum == target) {
                ans[0] = values[left][1];
                ans[1] = values[right][1];
                return ans;
            } else if(sum > target) {
                right--;
            } else {
                left++;
            }
        }

        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        TwoSum solution = new TwoSum();

        test(solution, new int[]{2, 7, 11, 15}, 9, new int[]{0, 1});
        test(solution, new int[]{3, 2, 4}, 6, new int[]{1, 2});
        test(solution, new int[]{3, 3}, 6, new int[]{0, 1});
        test(solution, new int[]{1, 2, 3}, 7, new int[]{-1, -1});
    }

    private static void test(TwoSum solution, int[] nums, int target, int[] expected) {
        int[] actual = solution.twoSum(nums, target);
        boolean passed = Arrays.equals(actual, expected);

        System.out.println("Input=" + Arrays.toString(nums) + ", target=" + target);
        System.out.println("Expected indices=" + Arrays.toString(expected));
        System.out.println("Actual indices=" + Arrays.toString(actual));
        System.out.println(passed ? "PASS" : "FAIL");
        System.out.println();
    }
}
