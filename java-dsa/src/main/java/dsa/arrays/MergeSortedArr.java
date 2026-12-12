package dsa.arrays;
import java.util.*;

public class MergeSortedArr {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        // Compare the largest valid value in nums1 with the smallest in nums2.
        int left = m - 1;
        int right = 0;

        while(left >= 0 && right < n) {
            if(nums1[left] > nums2[right]) {
                // Move out-of-order values to the array where they belong.
                swap(nums1, nums2, left, right);
                left--;
                right++;
            } else {
                break;
            }
        }

        // Sort both partitions after the boundary values have been exchanged.
        Arrays.sort(nums1, 0, m);
        Arrays.sort(nums2);

        // Copy nums2 into the unused tail of nums1 to form the merged array.
        for(int i = m; i < m + n; i++) {
            nums1[i] = nums2[i - m];
        }
    }

    // Exchange one value from each array.
    public static void swap(int[] nums1, int[] nums2, int left, int right) {
        int temp = nums1[left];
        nums1[left] = nums2[right];
        nums2[right] = temp;
    }


    public static void main(String[] args) {
        runTest("standard merge",
                new int[]{1, 2, 3, 0, 0, 0}, 3,
                new int[]{2, 5, 6}, 3,
                new int[]{1, 2, 2, 3, 5, 6});
        runTest("empty second array",
                new int[]{1}, 1,
                new int[]{}, 0,
                new int[]{1});
        runTest("empty first array",
                new int[]{0, 0}, 0,
                new int[]{1, 2}, 2,
                new int[]{1, 2});
        runTest("duplicates and negative values",
                new int[]{-3, 0, 4, 0, 0}, 3,
                new int[]{-3, 4}, 2,
                new int[]{-3, -3, 0, 4, 4});
    }

    private static void runTest(String name, int[] nums1, int m, int[] nums2, int n, int[] expected) {
        new MergeSortedArr().merge(nums1, m, nums2, n);
        if (!Arrays.equals(nums1, expected)) {
            throw new AssertionError(name + " failed: expected "
                    + Arrays.toString(expected) + ", got " + Arrays.toString(nums1));
        }
        System.out.println(name + ": passed");
    }
}
