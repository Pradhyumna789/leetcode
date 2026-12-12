package dsa.arrays;

import java.util.Arrays;

public class MaxiProductSubArr {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int prefix = 1;
        int suffix = 1;
        int maxi = Integer.MIN_VALUE;

        for(int i = 0; i < n; i++) {
            // Reset a product to 1 after it becomes zero.
            if(prefix == 0) prefix = 1;
            if(suffix == 0) suffix = 1;

            // Track products from both ends because a negative value can swap the roles
            // of the maximum and minimum products.
            prefix *= nums[i];
            suffix *= nums[n - i - 1];
            
            maxi = Math.max(maxi, Math.max(prefix, suffix));
        }

        return maxi;
    }

    public static void main(String[] args) {
        MaxiProductSubArr solution = new MaxiProductSubArr();

        test(solution, new int[]{2, 3, -2, 4}, 6);
        test(solution, new int[]{-2, 0, -1}, 0);
        test(solution, new int[]{-2, 3, -4}, 24);
    }

    private static void test(MaxiProductSubArr solution, int[] nums, int expected) {
        int actual = solution.maxProduct(nums);
        boolean passed = actual == expected;

        System.out.println("Input=" + Arrays.toString(nums));
        System.out.println("Expected=" + expected);
        System.out.println("Actual=" + actual);
        System.out.println(passed ? "PASS" : "FAIL");
        System.out.println();
    }
}
