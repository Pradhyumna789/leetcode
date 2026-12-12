package dsa.arrays;

class ReversePairs {
    public int reversePairs(int[] nums) {
        return mergeSort(nums, 0, nums.length - 1);
    }

    public int mergeSort(int[] nums, int low, int high) {
        if (low == high) {
            return 0;
        }

        int mid = (low + high) / 2;
        int count = 0;

        count += mergeSort(nums, low, mid);
        count += mergeSort(nums, mid + 1, high);
        // Count cross-half pairs while both halves are still unsorted.
        count += countPairs(nums, low, mid, high);
        merge(nums, low, mid, high); 

        return count;
    }

    public int countPairs(int[] nums, int low, int mid, int high) {
        int count = 0;
        int i = low;
        int j = mid + 1;

        while(i <= mid) {
            // Move j forward until nums[i] is no longer greater than 2 * nums[j].
            while(j <= high && (long) nums[i] > 2L * nums[j]) {
                j++;
            }

            i++;

            count += (j - (mid + 1));
        }

        return count;
    }

    public static void merge(int[] nums, int low, int mid, int high) {
        int[] temp = new int[high - low + 1];
        int left = low;
        int right = mid + 1;
        int k = 0;

        while(left <= mid && right <= high) {
            if(nums[left] < nums[right]) {
                temp[k] = nums[left];
                left++;
                k++;
            } else {
                temp[k] = nums[right];
                right++;
                k++;
            }
        }

        while(left <= mid) {
            temp[k] = nums[left];
            left++;
            k++;
        }

        while(right <= high) {
            temp[k] = nums[right];
            right++;
            k++;            
        }

       left = low;
       for(int x = 0; x < temp.length; x++) {
            nums[left] = temp[x];
            left++;
        }
    }

    public static void main(String[] args) {
        runTest("first example", new int[]{1, 3, 2, 3, 1}, 2);
        runTest("second example", new int[]{2, 4, 3, 5, 1}, 3);
        runTest("negative values", new int[]{-5, -5}, 1);
        runTest("strict comparison boundary", new int[]{-2, -1}, 0);
        runTest("single value", new int[]{1}, 0);
        runTest("large values", new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE}, 0);
        System.out.println("All test cases passed.");
    }

    private static void runTest(String name, int[] nums, int expected) {
        int actual = new ReversePairs().reversePairs(nums);
        if (actual != expected) {
            throw new AssertionError(name + " failed: expected " + expected + ", got " + actual);
        }
        System.out.println(name + ": passed");
    }
}


