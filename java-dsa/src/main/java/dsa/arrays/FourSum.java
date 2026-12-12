package dsa.arrays;
import java.util.*;

public class FourSum {
        public List<List<Integer>> fourSum(int[] nums, int target) {
        int n = nums.length;
            // Sorting enables duplicate skipping and the two-pointer search.
        Arrays.sort(nums);

        List<List<Integer>> ans = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            // Skip duplicate values for the first fixed element.
            if(i > 0 && nums[i] == nums[i - 1]) continue;

            for(int j = i + 1; j < n; j++) {
                // Skip duplicate values for the second fixed element.
                if(j > i + 1 && nums[j] == nums[j - 1]) continue;

                int k = j + 1;
                int l = n - 1;

                while(k < l) {
                    // Use a long sum to avoid integer overflow.
                    long sum = (long) nums[i] + nums[j] + nums[k] + nums[l];

                    if(sum > target) {
                        l--;
                    } else if(sum < target) {
                        k++;
                    } else {
                        List<Integer> temp = Arrays.asList(nums[i], nums[j], nums[k], nums[l]);
                        ans.add(temp);
                        k++;
                        l--;

                        // Skip duplicate values from both ends of the remaining range.
                        while(k < l && nums[k] == nums[k - 1]) k++;
                        while(k < l && nums[l] == nums[l + 1]) l--; 
                    }
                }
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        FourSum solution = new FourSum();

        int[][] testNums = {
            {1, 0, -1, 0, -2, 2},
            {2, 2, 2, 2},
            {1, 2, 3, 4},
            {},
            {1, 2, 3, 4, 5, 6},
            {-1000000000, -1000000000, 1000000000, 1000000000}
        };

        int[] testTargets = {0, 8, 10, 0, 13, 0};

        List<List<List<Integer>>> expected = Arrays.asList(
            Arrays.asList(
                Arrays.asList(-2, -1, 1, 2),
                Arrays.asList(-2, 0, 0, 2),
                Arrays.asList(-1, 0, 0, 1)
            ),
            Arrays.asList(Arrays.asList(2, 2, 2, 2)),
            Arrays.asList(Arrays.asList(1, 2, 3, 4)),
            Arrays.<List<Integer>>asList(),
            Arrays.asList(Arrays.asList(1, 2, 4, 6), Arrays.asList(1, 3, 4, 5)),
            Arrays.asList(Arrays.asList(-1000000000, -1000000000, 1000000000, 1000000000))
        );

        for (int i = 0; i < testNums.length; i++) {
            List<List<Integer>> actual = solution.fourSum(testNums[i], testTargets[i]);
            if (!actual.equals(expected.get(i))) {
                System.out.println("Test case " + (i + 1) + " failed: expected " +
                        expected.get(i) + ", got " + actual);
                return;
            }
        }

        System.out.println("All test cases passed.");
    }
}
