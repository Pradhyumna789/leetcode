package dsa.arrays;

import java.util.Arrays;

public class NextPermutation {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int ind = -1;

        // Find the first position from the right that can be increased.
        for(int i = n - 2; i >= 0; i--) {
            if(nums[i] < nums[i + 1]) {
                ind = i;
                break;
            }

        }

        if(ind == -1) {
            // If no increase point exists, the sequence is already the largest permutation.
            reverse(nums, 0, n - 1);
            return;
        }

        // Swap with the smallest value greater than nums[ind].
        for(int i = n - 1; i >= 0; i--) {
            if(nums[i] > nums[ind]) {
                swap(nums, ind, i);
                break;
            }
        }

        // Sort the suffix by reversing it because it is currently in descending order.
        reverse(nums, ind + 1, n - 1);
        return;
    }

    public static void reverse(int[] nums, int start, int end) {
        while(start < end) {
            swap(nums, start, end);
            start++;
            end--;
        }
    }

    public static void swap(int[] nums, int ind, int i) {
        int temp = nums[ind];
        nums[ind] = nums[i];
        nums[i] = temp;
    }

    public static void main(String[] args) {
        NextPermutation solution = new NextPermutation();

        test(solution, new int[]{1, 2, 3}, new int[]{1, 3, 2});
        test(solution, new int[]{3, 2, 1}, new int[]{1, 2, 3});
        test(solution, new int[]{1, 1, 5}, new int[]{1, 5, 1});
    }

    private static void test(NextPermutation solution, int[] input, int[] expected) {
        int[] actual = Arrays.copyOf(input, input.length);
        solution.nextPermutation(actual);
        boolean passed = Arrays.equals(actual, expected);

        System.out.println("Input=" + Arrays.toString(input));
        System.out.println("Expected=" + Arrays.toString(expected));
        System.out.println("Actual=" + Arrays.toString(actual));
        System.out.println(passed ? "PASS" : "FAIL");
        System.out.println();
    }
}
