package dsa.arrays;

import java.util.Arrays;

public class SortColors {
    public void swap(int[] nums, int a, int b) {
        int temp = nums[a]; 
        nums[a] = nums[b]; 
        nums[b] = temp; 
    }

    public void sortColors(int[] nums) {
        int n = nums.length;
        int low = 0;
        int mid = 0;
        int high = n - 1;

        // Keep all 0s on the left and all 2s on the right.
        while(mid <= high) {
            if(nums[mid] == 0) {
                swap(nums, mid, low);
                mid++;
                low++;
            } else if(nums[mid] == 2) {
                swap(nums, mid, high);
                high--;
            } else {
                mid++;
            }
        }
    }

    public static void main(String[] args) {
        SortColors solution = new SortColors();

        test(solution, new int[]{2, 0, 2, 1, 1, 0}, new int[]{0, 0, 1, 1, 2, 2});
        test(solution, new int[]{2, 0, 1}, new int[]{0, 1, 2});
        test(solution, new int[]{0, 0, 1, 2, 2}, new int[]{0, 0, 1, 2, 2});
    }

    private static void test(SortColors solution, int[] input, int[] expected) {
        int[] actual = Arrays.copyOf(input, input.length);
        solution.sortColors(actual);
        boolean passed = Arrays.equals(actual, expected);

        System.out.println("Input=" + Arrays.toString(input));
        System.out.println("Expected=" + Arrays.toString(expected));
        System.out.println("Actual=" + Arrays.toString(actual));
        System.out.println(passed ? "PASS" : "FAIL");
        System.out.println();
    }
}
