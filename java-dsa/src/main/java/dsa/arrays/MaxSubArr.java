package dsa.arrays;

import java.util.Arrays;

public class MaxSubArr {
    public int maxSubArray(int[] nums) {
        int sum = 0;
        int n = nums.length;
        int maxi = Integer.MIN_VALUE;

        for(int i = 0; i < n; i++) {
            // Extend the current subarray or start a new one at the current element.
            sum += nums[i];

            if(sum > maxi) {
                maxi = sum;
            }

            if(sum < 0) {
                // A negative running sum cannot improve any future subarray.
                sum = 0;
            }
        }

        return maxi;
    }

    public static void main(String[] args) {
        MaxSubArr solution = new MaxSubArr();

        test(solution, new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}, 6);
        test(solution, new int[]{1}, 1);
        test(solution, new int[]{-3, -2, -5}, -2);
    }

    private static void test(MaxSubArr solution, int[] nums, int expected) {
        int actual = solution.maxSubArray(nums);
        boolean passed = actual == expected;

        System.out.println("Input=" + Arrays.toString(nums));
        System.out.println("Expected=" + expected);
        System.out.println("Actual=" + actual);
        System.out.println(passed ? "PASS" : "FAIL");
        System.out.println();
    }
}
