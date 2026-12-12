package dsa.arrays;

import java.util.Arrays;

public class removeDuplicatesFromSortedArr {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        int j = 0;
        for(int i = 0; i < n; i++) {
            // Copy only the first occurrence of each distinct value.
            if(nums[i] != nums[j]) {
                nums[j + 1] = nums[i];
                j++;
            }
        }

        return j + 1;
    }

    public static void main(String[] args) {
        removeDuplicatesFromSortedArr solution = new removeDuplicatesFromSortedArr();

        test(solution, new int[]{1, 1, 2}, 2, new int[]{1, 2});
        test(solution, new int[]{0, 0, 1, 1, 1, 2, 2, 3}, 4, new int[]{0, 1, 2, 3});
        test(solution, new int[]{1, 2, 3}, 3, new int[]{1, 2, 3});
    }

    private static void test(removeDuplicatesFromSortedArr solution, int[] input,
                             int expectedLength, int[] expectedValues) {
        int[] nums = Arrays.copyOf(input, input.length);
        int actualLength = solution.removeDuplicates(nums);
        int[] actualValues = Arrays.copyOf(nums, actualLength);
        boolean passed = actualLength == expectedLength
                && Arrays.equals(actualValues, expectedValues);

        System.out.println("Input=" + Arrays.toString(input));
        System.out.println("Expected length=" + expectedLength + ", values="
                + Arrays.toString(expectedValues));
        System.out.println("Actual length=" + actualLength + ", values="
                + Arrays.toString(actualValues));
        System.out.println(passed ? "PASS" : "FAIL");
        System.out.println();
    }
}
