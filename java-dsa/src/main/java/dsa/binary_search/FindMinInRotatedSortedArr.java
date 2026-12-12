package dsa.binary_search;

public class FindMinInRotatedSortedArr {
    public int findMin(int[] nums) {
        int n = nums.length;
        int low = 0, high = n - 1;
        int ans = Integer.MAX_VALUE;

        while(low <= high) {
            int mid = (low + high) / 2;
            if(nums[low] <= nums[mid]) {
                // The left half is sorted, so nums[low] is a candidate minimum.
                ans = Math.min(ans, nums[low]);
                low = mid + 1;
            } else {    
                ans = Math.min(ans, nums[mid]);
                high = mid - 1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        FindMinInRotatedSortedArr solution = new FindMinInRotatedSortedArr();
        int[][] testCases = {
            {3, 4, 5, 1, 2},
            {4, 5, 6, 7, 0, 1, 2},
            {11, 13, 15, 17},
            {2, 1},
            {1},
            {5, 6, 7, 8, 9, 1, 2, 3, 4}
        };
        int[] expected = {1, 0, 11, 1, 1, 1};

        for (int i = 0; i < testCases.length; i++) {
            int actual = solution.findMin(testCases[i]);
            if (actual != expected[i]) {
                throw new AssertionError(
                    "Test case " + (i + 1) + " failed: expected " + expected[i]
                        + ", got " + actual
                );
            }
            System.out.println("Test case " + (i + 1) + " passed");
        }
    }
}
