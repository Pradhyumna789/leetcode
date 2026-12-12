package dsa.arrays;
import java.util.*;

public class ThreeSum {
        public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;

        // Sorting enables duplicate skipping and the two-pointer search.
        Arrays.sort(nums);

        for(int i = 0; i < n - 2; i++) {
            // Skip duplicate values for the fixed element.
            if(i > 0 && nums[i] == nums[i - 1]) continue; 

            int j = i + 1; 
            int k = n - 1; 

            while (j < k) { 

                int sum = nums[i] + nums[j] + nums[k]; 

                if(sum > 0) {
                    k--; 
                } else if(sum < 0) {
                    j++;
                } else {
                    List<Integer> temp = new ArrayList<>();
                    temp.add(nums[i]);
                    temp.add(nums[j]);
                    temp.add(nums[k]);
                    j++;
                    k--;

                    ans.add(temp);

                    // Skip duplicate values for the remaining pair.
                    while(j < k && nums[j] == nums[j - 1]) j++;
                    while(j < k && nums[k] == nums[k + 1]) k--;
                }
            }
        }
        
        return ans;
    }

    public static void main(String[] args) {
        ThreeSum solution = new ThreeSum();

        test(solution, new int[]{-1, 0, 1, 2, -1, -4},
                Arrays.asList(Arrays.asList(-1, -1, 2), Arrays.asList(-1, 0, 1)));
        test(solution, new int[]{0, 1, 1}, new ArrayList<>());
        test(solution, new int[]{0, 0, 0}, Arrays.asList(Arrays.asList(0, 0, 0)));
    }

    private static void test(ThreeSum solution, int[] nums, List<List<Integer>> expected) {
        int[] input = Arrays.copyOf(nums, nums.length);
        List<List<Integer>> actual = solution.threeSum(nums);
        boolean passed = new HashSet<>(actual).equals(new HashSet<>(expected));

        System.out.println("Input=" + Arrays.toString(input));
        System.out.println("Expected=" + expected);
        System.out.println("Actual=" + actual);
        System.out.println(passed ? "PASS" : "FAIL");
        System.out.println();
    }
}
