package dsa.arrays;
import java.util.*;

public class MajorityElement_2 {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        int ele1 = Integer.MIN_VALUE;
        int ele2 = Integer.MIN_VALUE;
        int cnt1 = 0;
        int cnt2 = 0;

        List<Integer> ans = new ArrayList<>();

        // First pass: maintain at most two candidates using extended Boyer-Moore voting.
        for(int i = 0; i < n; i++) {
            if(cnt1 == 0 && nums[i] != ele2) {
                ele1 = nums[i];
                cnt1++;
            } else if(cnt2 == 0 && nums[i] != ele1) {
                ele2 = nums[i];
                cnt2++;
            } else if(ele1 == nums[i]) {
                cnt1++;
            } else if(ele2 == nums[i]) {
                cnt2++;
            } else {
                cnt1--; 
                cnt2--;
            }
        }

        cnt1 = 0;
        cnt2 = 0;
        // Second pass: verify that both candidates occur more than n / 3 times.
        for(int i = 0; i < n; i++) {
            if(ele1 == nums[i]) {
                cnt1++;
            } 

            if(ele2 == nums[i]) {
                cnt2++;
            }
        }

        if(cnt1 > (n / 3)) {
            ans.add(ele1);
        }

        if(cnt2 > (n / 3)) {
            ans.add(ele2);
        }

        return ans;
    }

    public static void main(String[] args) {
        MajorityElement_2 solution = new MajorityElement_2();

        int[] nums1 = {3, 2, 3};
        int[] nums2 = {1, 2, 3};
        int[] nums3 = {1, 1, 1, 3, 3, 2, 2, 2};
        int[] nums4 = {3};
        int[] nums5 = {};

        test(solution, nums1, Arrays.asList(3));
        test(solution, nums2, Arrays.asList());
        test(solution, nums3, Arrays.asList(1, 2));
        test(solution, nums4, Arrays.asList(3));
        test(solution, nums5, Arrays.asList());
    }

    private static void test(MajorityElement_2 solution, int[] nums, List<Integer> expected) {
        List<Integer> actual = solution.majorityElement(nums);
        boolean passed = actual.size() == expected.size()
                && actual.containsAll(expected);

        System.out.println("nums=" + Arrays.toString(nums));
        System.out.println("Expected=" + expected);
        System.out.println("Actual=" + actual);
        System.out.println(passed ? "PASS" : "FAIL");
        System.out.println();
    }
}
