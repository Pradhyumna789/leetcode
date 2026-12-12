package dsa.arrays;

import java.util.Arrays;

public class MajorityElement {
    public int majorityEle(int[] nums) {
        int n = nums.length;
        int el = 0;
        int count = 0;

        // First pass: find the possible majority candidate.
        for (int i = 0; i < n; i++) {
            if (count == 0) {
                el = nums[i];
                count = 1;
            } else if (el == nums[i]) {
                count++;
            } else {
                count--;
            }
        }

        int count1 = 0;
        // Second pass: verify that the candidate exceeds half the array length.
        for (int i = 0; i < n; i++) {
            if (el == nums[i]) {
                count1++;
            }
        }

        if (count1 > (n / 2)) {
            return el;
        }

        return -1;
    }

    public static void main(String[] args) {
        MajorityElement solution = new MajorityElement();

        int[] nums1 = {3, 2, 3};
        int[] nums2 = {2, 2, 1, 1, 1, 2, 2};
        int[] nums3 = {1, 2, 3};
        int[] nums4 = {-1, -1, 2, 2, -1};
        int[] nums5 = {7};
        int[] nums6 = {};

        test(solution, nums1, 3);
        test(solution, nums2, 2);
        test(solution, nums3, -1);
        test(solution, nums4, -1);
        test(solution, nums5, 7);
        test(solution, nums6, -1);
    }

    private static void test(MajorityElement solution, int[] nums, int expected) {
        int actual = solution.majorityEle(nums);
        boolean passed = actual == expected;

        System.out.println("nums=" + Arrays.toString(nums));
        System.out.println("Expected=" + expected);
        System.out.println("Actual=" + actual);
        System.out.println(passed ? "PASS" : "FAIL");
        System.out.println();
    }
}
