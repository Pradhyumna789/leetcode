package dsa.arrays;

import java.util.Arrays;

public class RearrangeArrElesBySign {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int posIndex = 0;
        int negIndex = 1;

        int[] ans = new int[n];

        // Place positives at even indices and negatives at odd indices.
        for(int i = 0; i < n; i++) {
            if(nums[i] > 0) {
                ans[posIndex] = nums[i];
                posIndex += 2; 
            } else {
                ans[negIndex] = nums[i];
                negIndex += 2;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        RearrangeArrElesBySign solution = new RearrangeArrElesBySign();

        test(solution, new int[]{3, 1, -2, -5, 2, -4}, new int[]{3, -2, 1, -5, 2, -4});
        test(solution, new int[]{1, -1}, new int[]{1, -1});
        test(solution, new int[]{5, -3, 4, -2}, new int[]{5, -3, 4, -2});
    }

    private static void test(RearrangeArrElesBySign solution, int[] input, int[] expected) {
        int[] actual = solution.rearrangeArray(input);
        boolean passed = Arrays.equals(actual, expected);

        System.out.println("Input=" + Arrays.toString(input));
        System.out.println("Expected=" + Arrays.toString(expected));
        System.out.println("Actual=" + Arrays.toString(actual));
        System.out.println(passed ? "PASS" : "FAIL");
        System.out.println();
    }
}
