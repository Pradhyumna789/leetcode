package dsa.arrays;
import java.util.*;

public class leftRotateArrByK {
    public static void reverse(int[] arr, int start, int end) {
        // Reverse the inclusive range in place.
        while(start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        runTest("standard rotation", new int[]{1, 2, 3, 4, 5}, 2, new int[]{3, 4, 5, 1, 2});
        runTest("k greater than length", new int[]{10, 20, 30, 40}, 6, new int[]{30, 40, 10, 20});
        runTest("zero rotation", new int[]{7, 8, 9}, 0, new int[]{7, 8, 9});
        runTest("single element", new int[]{42}, 3, new int[]{42});
        runTest("empty array", new int[]{}, 5, new int[]{});
        runTest("duplicates", new int[]{1, 1, 2, 1}, 1, new int[]{1, 2, 1, 1});
    }

    private static void leftRotate(int[] arr, int k) {
        if (arr.length == 0) {
            return;
        }

        k %= arr.length;
        if (k == 0) {
            return;
        }

        // Reverse the prefix, suffix, and full array to perform the left rotation.
        reverse(arr, 0, k - 1);
        reverse(arr, k, arr.length - 1);
        reverse(arr, 0, arr.length - 1);
    }

    private static void runTest(String name, int[] arr, int k, int[] expected) {
        leftRotate(arr, k);
        if (!Arrays.equals(arr, expected)) {
            throw new AssertionError(name + " failed: expected "
                    + Arrays.toString(expected) + ", got " + Arrays.toString(arr));
        }
        System.out.println(name + ": passed");
    }
}