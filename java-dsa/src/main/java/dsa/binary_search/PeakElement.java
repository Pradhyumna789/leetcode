package dsa.binary_search;

public class PeakElement {
    public int findPeakElement(int[] nums) {
        int n = nums.length;
        if(n == 1) return 0;
        if(nums[0] > nums[1]) return 0;
        if(nums[n - 1] > nums[n - 2]) return n - 1;

        int low = 1, high = n - 2;    
        while(low <= high) {
            int mid = (low + high) / 2;
            // A value greater than both neighbors is a peak.
            if(nums[mid] > nums[mid - 1] && nums[mid] > nums[mid + 1]) {
                return mid;
            // Move toward the side that contains an increasing slope.
            } else if(nums[mid] < nums[mid + 1]) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        PeakElement peakElement = new PeakElement();
        int[][] testCases = {
            {1, 2, 3, 1},
            {1, 2, 1, 3, 5, 6, 4},
            {1},
            {3, 2, 1},
            {1, 2, 3, 4, 5},
            {1, 3, 5, 4, 2}
        };

        for (int[] nums : testCases) {
            int result = peakElement.findPeakElement(nums);
            boolean valid = result >= 0
                && result < nums.length
                && (result == 0 || nums[result] > nums[result - 1])
                && (result == nums.length - 1 || nums[result] > nums[result + 1]);

            System.out.println("nums=" + java.util.Arrays.toString(nums)
                + " index=" + result
                + " valid=" + valid);
        }
    }
}
