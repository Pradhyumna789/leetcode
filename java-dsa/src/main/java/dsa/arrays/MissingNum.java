package dsa.arrays;

import java.util.Arrays;

public class MissingNum {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int sumOfArr = 0;

        // The expected sum for numbers 0 through n.
        int sum = (n * (n + 1)) / 2;

        for(int i = 0; i < n; i++) {
            sumOfArr += nums[i];
        }

        // The difference is the missing number.
        return sum - sumOfArr;
    }

    public static void main(String[] args) {
        MissingNum solution = new MissingNum();

        test(solution, new int[]{3, 0, 1}, 2);
        test(solution, new int[]{0, 1}, 2);
        test(solution, new int[]{9, 6, 4, 2, 3, 5, 7, 0, 1}, 8);
    }

    private static void test(MissingNum solution, int[] nums, int expected) {
        int actual = solution.missingNumber(nums);
        boolean passed = actual == expected;

        System.out.println("Input=" + Arrays.toString(nums));
        System.out.println("Expected=" + expected);
        System.out.println("Actual=" + actual);
        System.out.println(passed ? "PASS" : "FAIL");
        System.out.println();
    }
}
