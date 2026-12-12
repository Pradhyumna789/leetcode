package dsa.arrays;

import java.util.Arrays;

public class RightRotateArrByK {
    public void reverse(int[] nums, int start, int end) {
        // Reverse the inclusive range in place.
        while(start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }

    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;

        if(k == 0) {
            return;
        }

        // Reverse the suffix, prefix, and full array to rotate right.
        reverse(nums, n - k, n - 1);
        reverse(nums, 0, n - k - 1);
        reverse(nums, 0, n - 1);
    }

    public static void main(String[] args) {
        RightRotateArrByK solution = new RightRotateArrByK();

        test(solution, new int[]{1, 2, 3, 4, 5, 6, 7}, 3,
                new int[]{5, 6, 7, 1, 2, 3, 4});
        test(solution, new int[]{-1, -100, 3, 99}, 2, new int[]{3, 99, -1, -100});
        test(solution, new int[]{1, 2, 3}, 0, new int[]{1, 2, 3});
        test(solution, new int[]{1, 2, 3}, 4, new int[]{3, 1, 2});
    }

    private static void test(RightRotateArrByK solution, int[] input, int k, int[] expected) {
        int[] actual = Arrays.copyOf(input, input.length);
        solution.rotate(actual, k);
        boolean passed = Arrays.equals(actual, expected);

        System.out.println("Input=" + Arrays.toString(input) + ", k=" + k);
        System.out.println("Expected=" + Arrays.toString(expected));
        System.out.println("Actual=" + Arrays.toString(actual));
        System.out.println(passed ? "PASS" : "FAIL");
        System.out.println();
    }
}