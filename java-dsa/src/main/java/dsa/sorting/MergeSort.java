package dsa.sorting;

import java.util.Arrays;

public class MergeSort {
        public int[] sortArray(int[] nums) {
        if(nums.length == 0) {
            return nums;
        }

        mergeSort(nums, 0, nums.length - 1);
        return nums;
    }

    public static void merge(int[] nums, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];
        int i = left;
        int j = mid + 1;
        int k = 0;

        // Merge two sorted halves into a temporary array.
        while(i <= mid && j <= right) {
            if(nums[i] < nums[j]) {
                temp[k] = nums[i];
                i++;
                k++;
            } else {
                temp[k] = nums[j];
                j++;
                k++;
            }
        }

        while(i <= mid) {
            temp[k] = nums[i];
            i++;
            k++;
        }

        while(j <= right) {
            temp[k] = nums[j];
            j++;
            k++;
        }

        for(int x = 0; x < temp.length; x++) {
            nums[left] = temp[x];
            left++;
        }
    }

    public static void mergeSort(int[] nums, int left, int right) {
        if(left == right) {
            return;
        }

        // Divide the array until each subarray contains one element.
        int mid = (left + right) / 2;
        mergeSort(nums, left, mid);
        mergeSort(nums, mid + 1, right);
        merge(nums, left, mid, right);
    }

    public static void main(String[] args) {
        runTest("Empty array", new int[] {}, new int[] {});
        runTest("Unsorted array", new int[] {5, 2, 3, 1}, new int[] {1, 2, 3, 5});
        runTest("Duplicates", new int[] {5, 1, 1, 2, 0, 0}, new int[] {0, 0, 1, 1, 2, 5});
        runTest("Negative and positive values", new int[] {-4, 0, 7, 4, 9, -5, -1, -3}, new int[] {-5, -4, -3, -1, 0, 4, 7, 9});
        runTest("Single element", new int[] {42}, new int[] {42});
    }

    private static void runTest(String name, int[] input, int[] expected) {
        MergeSort mergeSort = new MergeSort();
        int[] actual = mergeSort.sortArray(input);

        if (!Arrays.equals(actual, expected)) {
            throw new AssertionError(name + " failed: expected " + Arrays.toString(expected)
                    + ", got " + Arrays.toString(actual));
        }

        System.out.println(name + " passed: " + Arrays.toString(actual));
    }
}
