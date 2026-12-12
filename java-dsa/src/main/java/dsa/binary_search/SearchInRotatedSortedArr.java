package dsa.binary_search;

public class SearchInRotatedSortedArr {
    public boolean search(int[] nums, int target) {
        int n = nums.length;
        int low = 0, high = n - 1;

        while(low <= high) {
            int mid = (low + high) / 2;

            if(nums[mid] == target) {
                return true;
            }

            // Duplicate boundary values prevent determining which half is sorted.
            if(nums[low] == nums[mid] && nums[mid] == nums[high]){
                low++; 
                high--;
                continue;
            }

            if(nums[low] <= nums[mid]) {
                // Search the sorted left half when it contains the target.
                if(nums[low] <= target && target <= nums[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            } else {
                if(nums[mid] <= target && target <= nums[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {
        SearchInRotatedSortedArr solution = new SearchInRotatedSortedArr();
        int[][] testCases = {
            {2, 5, 6, 0, 0, 1, 2},
            {2, 5, 6, 0, 0, 1, 2},
            {1, 1, 1, 1, 1},
            {1, 1, 1, 1, 1},
            {1},
            {1, 3},
            {1, 3},
            {1, 3},
            {3, 1}
        };
        int[] targets = {0, 3, 1, 2, 1, 1, 3, 0, 1};
        boolean[] expected = {true, false, true, false, true, true, true, false, true};

        for (int i = 0; i < testCases.length; i++) {
            boolean actual = solution.search(testCases[i], targets[i]);
            if (actual != expected[i]) {
                throw new AssertionError(
                    "Test case " + (i + 1) + " failed: nums="
                        + java.util.Arrays.toString(testCases[i])
                        + ", target=" + targets[i]
                        + ", expected " + expected[i] + ", got " + actual
                );
            }
            System.out.println("Test case " + (i + 1) + " passed");
        }
    }
}
